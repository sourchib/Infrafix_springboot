package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressRequest {
    private Long assignmentId;
    private Long actorId;
    private Long statusFromId;
    private Long statusToId;
    private String note;
    private String attachmentUrl;
}
