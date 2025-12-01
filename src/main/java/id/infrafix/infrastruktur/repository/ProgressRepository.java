package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    List<Progress> findByAssignmentId(Long assignmentId);
    List<Progress> findByActorId(Long actorId);
    List<Progress> findByStatusToId(Long statusToId);
}
