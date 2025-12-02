package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);
    List<Notification> findByIsRead(Boolean isRead);
    @Query("SELECT n FROM Notification n WHERE n.assignment.assignment_id = :assignmentId")
    List<Notification> findByAssignment_id(Long assignmentId);
    @Query("SELECT n FROM Notification n WHERE n.user.id = :userId AND n.assignment.assignment_id = :assignmentId")
    Optional<Notification> findByUserIdAndAssignment_id(Long userId, Long assignmentId);
}
