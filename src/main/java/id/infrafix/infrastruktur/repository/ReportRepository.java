package id.infrafix.infrastruktur.repository;

import id.infrafix.infrastruktur.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    Optional<Report> findByReportIdentifier(String reportIdentifier);
    @Query("SELECT r FROM Report r WHERE r.status.statusId = :statusId")
    List<Report> findByStatus_statusId(Long statusId);
    List<Report> findByReporterUserId(Long reporterUserId);
    List<Report> findByAssignedToUserId(Long assignedToUserId);
    @Query("SELECT r FROM Report r WHERE r.category.categoryId = :categoryId")
    List<Report> findByCategory_categoryId(Long categoryId);
}
