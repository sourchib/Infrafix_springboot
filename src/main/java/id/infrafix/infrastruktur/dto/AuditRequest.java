package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditRequest {
    private String entity;
    private Long entityId;
    private Long actorId;
    private String actionType;
    private String oldValues;
    private String newValues;
}
