package id.infrafix.infrastruktur.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressRequest {
    @NotNull(message = "Assignment ID is mandatory")
    private Long assignmentId;
    @NotNull(message = "Actor ID is mandatory")
    private Long actorId;
    private Long statusFromId;
    @NotNull(message = "Status To ID is mandatory")
    private Long statusToId;
    private String note;
    private String attachmentUrl;
}
