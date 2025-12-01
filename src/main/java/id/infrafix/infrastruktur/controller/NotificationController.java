package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.NotificationRequest;
import id.infrafix.infrastruktur.dto.NotificationResponse;
import id.infrafix.infrastruktur.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse createNotification(@RequestBody NotificationRequest notificationRequest) {
        return notificationService.createNotification(notificationRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<NotificationResponse> getAllNotifications(Pageable pageable) {
        return notificationService.getAllNotifications(pageable);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<NotificationResponse> getAllNotificationsNonPaginated() {
        return notificationService.getAllNotifications();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NotificationResponse getNotificationById(@PathVariable Long id) {
        return notificationService.getNotificationById(id);
    }

    @GetMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public List<NotificationResponse> getNotificationsByUserId(@PathVariable Long userId) {
        return notificationService.getNotificationsByUserId(userId);
    }

    @GetMapping("/read/{isRead}")
    @ResponseStatus(HttpStatus.OK)
    public List<NotificationResponse> getNotificationsByReadStatus(@PathVariable Boolean isRead) {
        return notificationService.getNotificationsByReadStatus(isRead);
    }

    @GetMapping("/assignment/{assignmentId}")
    @ResponseStatus(HttpStatus.OK)
    public List<NotificationResponse> getNotificationsByAssignmentId(@PathVariable Long assignmentId) {
        return notificationService.getNotificationsByAssignmentId(assignmentId);
    }

    @GetMapping("/user/{userId}/assignment/{assignmentId}")
    @ResponseStatus(HttpStatus.OK)
    public NotificationResponse getNotificationByUserIdAndAssignmentId(@PathVariable Long userId, @PathVariable Long assignmentId) {
        return notificationService.getNotificationByUserIdAndAssignmentId(userId, assignmentId);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NotificationResponse updateNotification(@PathVariable Long id, @RequestBody NotificationRequest notificationRequest) {
        return notificationService.updateNotification(id, notificationRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
    }
}
