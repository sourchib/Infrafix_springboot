package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditResponse {
    private Long auditId;
    private String entity;
    private Long entityId;
    private Long actorId;
    private String actionType;
    private String oldValues;
    private String newValues;
    private OffsetDateTime createdAt;
}
