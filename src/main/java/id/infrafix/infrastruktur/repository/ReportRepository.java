package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    Optional<Report> findByReportIdentifier(String reportIdentifier);
    List<Report> findByStatusId(Long statusId);
    List<Report> findByReporterUserId(Long reporterUserId);
    List<Report> findByAssignedToUserId(Long assignedToUserId);
    List<Report> findByCategoryId(Long categoryId);
}
