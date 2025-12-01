package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Audit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditRepository extends JpaRepository<Audit, Long> {
    List<Audit> findByActorId(Long actorId);
    List<Audit> findByEntity(String entity);
    List<Audit> findByEntityId(Long entityId);
    List<Audit> findByActionType(String actionType);
}
