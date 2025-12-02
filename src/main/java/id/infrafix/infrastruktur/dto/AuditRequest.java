package id.infrafix.infrastruktur.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditRequest {
    @NotBlank(message = "Entity is mandatory")
    @Size(max = 50, message = "Entity cannot exceed 50 characters")
    private String entity;
    @NotNull(message = "Entity ID is mandatory")
    private Long entityId;
    @NotNull(message = "Actor ID is mandatory")
    private Long actorId;
    @NotBlank(message = "Action type is mandatory")
    @Size(max = 20, message = "Action type cannot exceed 20 characters")
    private String actionType;
    private String oldValues;
    private String newValues;
}
