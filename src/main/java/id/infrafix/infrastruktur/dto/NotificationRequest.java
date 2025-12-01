package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest {
    private Long userId;
    private Long assignmentId;
    private String channel;
    private String title;
    private String body;
    private Boolean isRead;
    private OffsetDateTime sentAt;
}
