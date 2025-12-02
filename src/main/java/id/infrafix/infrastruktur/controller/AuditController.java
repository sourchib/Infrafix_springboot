package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.AuditRequest;
import id.infrafix.infrastruktur.dto.AuditResponse;
import id.infrafix.infrastruktur.service.AuditService;
import id.infrafix.infrastruktur.service.ExcelExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/audits")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;
    private final ExcelExportService excelExportService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuditResponse createAudit(@RequestBody AuditRequest auditRequest) {
        return auditService.createAudit(auditRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<AuditResponse> getAllAudits(Pageable pageable) {
        return auditService.getAllAudits(pageable);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<AuditResponse> getAllAuditsNonPaginated() {
        return auditService.getAllAudits();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AuditResponse getAuditById(@PathVariable Long id) {
        return auditService.getAuditById(id);
    }

    @GetMapping("/actor/{actorId}")
    @ResponseStatus(HttpStatus.OK)
    public List<AuditResponse> getAuditsByActorId(@PathVariable Long actorId) {
        return auditService.getAuditsByActorId(actorId);
    }

    @GetMapping("/entity/{entity}")
    @ResponseStatus(HttpStatus.OK)
    public List<AuditResponse> getAuditsByEntity(@PathVariable String entity) {
        return auditService.getAuditsByEntity(entity);
    }

    @GetMapping("/entityId/{entityId}")
    @ResponseStatus(HttpStatus.OK)
    public List<AuditResponse> getAuditsByEntityId(@PathVariable Long entityId) {
        return auditService.getAuditsByEntityId(entityId);
    }

    @GetMapping("/actionType/{actionType}")
    @ResponseStatus(HttpStatus.OK)
    public List<AuditResponse> getAuditsByActionType(@PathVariable String actionType) {
        return auditService.getAuditsByActionType(actionType);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AuditResponse updateAudit(@PathVariable Long id, @RequestBody AuditRequest auditRequest) {
        return auditService.updateAudit(id, auditRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAudit(@PathVariable Long id) {
        auditService.deleteAudit(id);
    }

    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportAuditsToExcel() throws IOException {
        ByteArrayOutputStream outputStream = excelExportService.exportAuditLogsToExcel();
        byte[] excelBytes = outputStream.toByteArray();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "audit_logs.xlsx");
        headers.setContentLength(excelBytes.length);

        return new ResponseEntity<>(excelBytes, headers, HttpStatus.OK);
    }
}
