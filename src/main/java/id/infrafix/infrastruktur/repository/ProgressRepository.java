package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    @Query("SELECT p FROM Progress p WHERE p.assignment.assignment_id = :assignmentId")
    List<Progress> findByAssignment_id(Long assignmentId);
    @Query("SELECT p FROM Progress p WHERE p.actor.id = :actorId")
    List<Progress> findByActor_id(Long actorId);
    @Query("SELECT p FROM Progress p WHERE p.statusTo.statusId = :statusToId")
    List<Progress> findByStatusTo_statusId(Long statusToId);
}
