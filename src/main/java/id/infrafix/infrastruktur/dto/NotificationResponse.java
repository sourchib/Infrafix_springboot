package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationResponse {
    private Long notificationId;
    private Long userId;
    private Long assignmentId;
    private String channel;
    private String title;
    private String body;
    private Boolean isRead;
    private OffsetDateTime createdAt;
    private OffsetDateTime sentAt;
}
