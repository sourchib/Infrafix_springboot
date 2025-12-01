package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import id.infrafix.infrastruktur.model.Assignment;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.model.User;
import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressResponse {
    private Long progressId;
    private Assignment assignment;
    private User actor;
    private Status statusFrom;
    private Status statusTo;
    private String note;
    private String attachmentUrl;
    private OffsetDateTime createdAt;
}
