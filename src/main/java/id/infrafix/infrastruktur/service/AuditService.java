package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.AuditRequest;
import id.infrafix.infrastruktur.dto.AuditResponse;
import id.infrafix.infrastruktur.model.Audit;
import id.infrafix.infrastruktur.model.User;
import id.infrafix.infrastruktur.repository.AuditRepository;
import id.infrafix.infrastruktur.repository.UserRepository;
import id.infrafix.infrastruktur.handler.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;
    private final UserRepository userRepository;

    public AuditResponse createAudit(AuditRequest auditRequest) {
        User actor = userRepository.findById(auditRequest.getActorId())
                .orElseThrow(() -> new NotFoundException("Actor user not found with id: " + auditRequest.getActorId()));

        Audit audit = new Audit();
        audit.setEntity(auditRequest.getEntity());
        audit.setEntityId(auditRequest.getEntityId());
        audit.setActor(actor);
        audit.setActionType(auditRequest.getActionType());
        audit.setOldValues(auditRequest.getOldValues());
        audit.setNewValues(auditRequest.getNewValues());

        Audit savedAudit = auditRepository.save(audit);
        return mapToAuditResponse(savedAudit);
    }

    public Page<AuditResponse> getAllAudits(Pageable pageable) {
        return auditRepository.findAll(pageable)
                .map(this::mapToAuditResponse);
    }

    public List<AuditResponse> getAllAudits() {
        List<Audit> audits = auditRepository.findAll();
        return audits.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    public AuditResponse getAuditById(Long id) {
        Audit audit = auditRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Audit not found with id: " + id));
        return mapToAuditResponse(audit);
    }

    public List<AuditResponse> getAuditsByActorId(Long actorId) {
        List<Audit> audits = auditRepository.findByActorId(actorId);
        return audits.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    public List<AuditResponse> getAuditsByEntity(String entity) {
        List<Audit> audits = auditRepository.findByEntity(entity);
        return audits.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    public List<AuditResponse> getAuditsByEntityId(Long entityId) {
        List<Audit> audits = auditRepository.findByEntityId(entityId);
        return audits.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    public List<AuditResponse> getAuditsByActionType(String actionType) {
        List<Audit> audits = auditRepository.findByActionType(actionType);
        return audits.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    public AuditResponse updateAudit(Long id, AuditRequest auditRequest) {
        Audit audit = auditRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Audit not found with id: " + id));

        User actor = userRepository.findById(auditRequest.getActorId())
                .orElseThrow(() -> new NotFoundException("Actor user not found with id: " + auditRequest.getActorId()));

        audit.setEntity(auditRequest.getEntity());
        audit.setEntityId(auditRequest.getEntityId());
        audit.setActor(actor);
        audit.setActionType(auditRequest.getActionType());
        audit.setOldValues(auditRequest.getOldValues());
        audit.setNewValues(auditRequest.getNewValues());

        Audit updatedAudit = auditRepository.save(audit);
        return mapToAuditResponse(updatedAudit);
    }

    public void deleteAudit(Long id) {
        auditRepository.deleteById(id);
    }

    private AuditResponse mapToAuditResponse(Audit audit) {
        Long actorId = (audit.getActor() != null) ? audit.getActor().getId() : null;
        return new AuditResponse(audit.getAuditId(), audit.getEntity(), audit.getEntityId(), actorId, audit.getActionType(), audit.getOldValues(), audit.getNewValues(), audit.getCreatedAt());
    }
}
