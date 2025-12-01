package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import id.infrafix.infrastruktur.model.Assignment;
import id.infrafix.infrastruktur.model.User;
import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationResponse {
    private Long notificationId;
    private User user;
    private Assignment assignment;
    private String channel;
    private String title;
    private String body;
    private Boolean isRead;
    private OffsetDateTime createdAt;
    private OffsetDateTime sentAt;
}
