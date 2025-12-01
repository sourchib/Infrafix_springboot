package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);
    List<Notification> findByIsRead(Boolean isRead);
    List<Notification> findByAssignmentId(Long assignmentId);
    Optional<Notification> findByUserIdAndAssignmentId(Long userId, Long assignmentId);
}
