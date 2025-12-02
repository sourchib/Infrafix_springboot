package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressResponse {
    private Long progressId;
    private Long assignmentId;
    private Long actorId;
    private Long statusFromId;
    private Long statusToId;
    private String note;
    private String attachmentUrl;
    private OffsetDateTime createdAt;
}
