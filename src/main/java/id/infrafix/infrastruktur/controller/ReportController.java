package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.ReportRequest;
import id.infrafix.infrastruktur.dto.ReportResponse;
import id.infrafix.infrastruktur.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestPart;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReportResponse createReport(
            @ModelAttribute ReportRequest reportRequest,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        reportRequest.setImageFile(imageFile);
        return reportService.createReport(reportRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ReportResponse> getAllReports(Pageable pageable) {
        return reportService.getAllReports(pageable);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<ReportResponse> getAllReportsNonPaginated() {
        return reportService.getAllReports();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReportResponse getReportById(@PathVariable Long id) {
        return reportService.getReportById(id);
    }

    @GetMapping("/identifier/{reportIdentifier}")
    @ResponseStatus(HttpStatus.OK)
    public ReportResponse getReportByIdentifier(@PathVariable String reportIdentifier) {
        return reportService.getReportByIdentifier(reportIdentifier);
    }

    @GetMapping("/status/{statusId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReportResponse> getReportsByStatusId(@PathVariable Long statusId) {
        return reportService.getReportsByStatusId(statusId);
    }

    @GetMapping("/reporter/{reporterUserId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReportResponse> getReportsByReporterUserId(@PathVariable Long reporterUserId) {
        return reportService.getReportsByReporterUserId(reporterUserId);
    }

    @GetMapping("/assignedTo/{assignedToUserId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReportResponse> getReportsByAssignedToUserId(@PathVariable Long assignedToUserId) {
        return reportService.getReportsByAssignedToUserId(assignedToUserId);
    }

    @GetMapping("/category/{categoryId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReportResponse> getReportsByCategoryId(@PathVariable Long categoryId) {
        return reportService.getReportsByCategoryId(categoryId);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReportResponse updateReport(
            @PathVariable Long id,
            @ModelAttribute ReportRequest reportRequest,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        reportRequest.setImageFile(imageFile);
        return reportService.updateReport(id, reportRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
    }
}
