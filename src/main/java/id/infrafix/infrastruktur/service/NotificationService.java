package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.NotificationRequest;
import id.infrafix.infrastruktur.dto.NotificationResponse;
import id.infrafix.infrastruktur.model.Assignment;
import id.infrafix.infrastruktur.model.Notification;
import id.infrafix.infrastruktur.model.User;
import id.infrafix.infrastruktur.repository.AssignmentRepository;
import id.infrafix.infrastruktur.repository.NotificationRepository;
import id.infrafix.infrastruktur.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository;

    public NotificationResponse createNotification(NotificationRequest notificationRequest) {
        User user = userRepository.findById(notificationRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + notificationRequest.getUserId()));

        Assignment assignment = null;
        if (notificationRequest.getAssignmentId() != null) {
            assignment = assignmentRepository.findById(notificationRequest.getAssignmentId())
                    .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + notificationRequest.getAssignmentId()));
        }

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setAssignment(assignment);
        notification.setChannel(notificationRequest.getChannel());
        notification.setTitle(notificationRequest.getTitle());
        notification.setBody(notificationRequest.getBody());
        notification.setIsRead(notificationRequest.getIsRead() != null ? notificationRequest.getIsRead() : false);
        notification.setSentAt(notificationRequest.getSentAt());

        Notification savedNotification = notificationRepository.save(notification);
        return mapToNotificationResponse(savedNotification);
    }

    public Page<NotificationResponse> getAllNotifications(Pageable pageable) {
        return notificationRepository.findAll(pageable)
                .map(this::mapToNotificationResponse);
    }

    public List<NotificationResponse> getAllNotifications() {
        List<Notification> notifications = notificationRepository.findAll();
        return notifications.stream()
                .map(this::mapToNotificationResponse)
                .collect(Collectors.toList());
    }

    public NotificationResponse getNotificationById(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        return mapToNotificationResponse(notification);
    }

    public List<NotificationResponse> getNotificationsByUserId(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserId(userId);
        return notifications.stream()
                .map(this::mapToNotificationResponse)
                .collect(Collectors.toList());
    }

    public List<NotificationResponse> getNotificationsByReadStatus(Boolean isRead) {
        List<Notification> notifications = notificationRepository.findByIsRead(isRead);
        return notifications.stream()
                .map(this::mapToNotificationResponse)
                .collect(Collectors.toList());
    }

    public List<NotificationResponse> getNotificationsByAssignmentId(Long assignmentId) {
        List<Notification> notifications = notificationRepository.findByAssignment_id(assignmentId);
        return notifications.stream()
                .map(this::mapToNotificationResponse)
                .collect(Collectors.toList());
    }

    public NotificationResponse getNotificationByUserIdAndAssignmentId(Long userId, Long assignmentId) {
        Notification notification = notificationRepository.findByUserIdAndAssignment_id(userId, assignmentId)
                .orElseThrow(() -> new RuntimeException("Notification not found for user: " + userId + " and assignment: " + assignmentId));
        return mapToNotificationResponse(notification);
    }

    public NotificationResponse updateNotification(Long id, NotificationRequest notificationRequest) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));

        User user = userRepository.findById(notificationRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + notificationRequest.getUserId()));

        Assignment assignment = null;
        if (notificationRequest.getAssignmentId() != null) {
            assignment = assignmentRepository.findById(notificationRequest.getAssignmentId())
                    .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + notificationRequest.getAssignmentId()));
        }

        notification.setUser(user);
        notification.setAssignment(assignment);
        notification.setChannel(notificationRequest.getChannel());
        notification.setTitle(notificationRequest.getTitle());
        notification.setBody(notificationRequest.getBody());
        notification.setIsRead(notificationRequest.getIsRead() != null ? notificationRequest.getIsRead() : notification.getIsRead());
        notification.setSentAt(notificationRequest.getSentAt());

        Notification updatedNotification = notificationRepository.save(notification);
        return mapToNotificationResponse(updatedNotification);
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

    private NotificationResponse mapToNotificationResponse(Notification notification) {
        Long userId = (notification.getUser() != null) ? notification.getUser().getId() : null;
        Long assignmentId = (notification.getAssignment() != null) ? notification.getAssignment().getAssignment_id() : null;
        return new NotificationResponse(notification.getNotificationId(), userId, assignmentId, notification.getChannel(), notification.getTitle(), notification.getBody(), notification.getIsRead(), notification.getCreatedAt(), notification.getSentAt());
    }
}
