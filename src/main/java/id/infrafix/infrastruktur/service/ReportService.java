package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.ReportRequest;
import id.infrafix.infrastruktur.dto.ReportResponse;
import id.infrafix.infrastruktur.model.Category;
import id.infrafix.infrastruktur.model.Report;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.model.User;
import id.infrafix.infrastruktur.repository.CategoryRepository;
import id.infrafix.infrastruktur.repository.ReportRepository;
import id.infrafix.infrastruktur.core.ImageUploadService;
import id.infrafix.infrastruktur.repository.StatusRepository;
import id.infrafix.infrastruktur.repository.UserRepository;
import id.infrafix.infrastruktur.handler.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;
    private final StatusRepository statusRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ImageUploadService imageUploadService;

    public ReportResponse createReport(ReportRequest reportRequest) throws IOException {
        Status status = statusRepository.findById(reportRequest.getStatusId())
                .orElseThrow(() -> new NotFoundException("Status not found with id: " + reportRequest.getStatusId()));

        User reporterUser = null;
        if (reportRequest.getReporterUserId() != null) {
            reporterUser = userRepository.findById(reportRequest.getReporterUserId())
                    .orElseThrow(() -> new NotFoundException("Reporter User not found with id: " + reportRequest.getReporterUserId()));
        }

        User assignedByUser = null;
        if (reportRequest.getAssignedByUserId() != null) {
            assignedByUser = userRepository.findById(reportRequest.getAssignedByUserId())
                    .orElseThrow(() -> new NotFoundException("Assigned By User not found with id: " + reportRequest.getAssignedByUserId()));
        }

        User assignedToUser = null;
        if (reportRequest.getAssignedToUserId() != null) {
            assignedToUser = userRepository.findById(reportRequest.getAssignedToUserId())
                    .orElseThrow(() -> new NotFoundException("Assigned To User not found with id: " + reportRequest.getAssignedToUserId()));
        }

        Category category = null;
        if (reportRequest.getCategoryId() != null) {
            category = categoryRepository.findById(reportRequest.getCategoryId())
                    .orElseThrow(() -> new NotFoundException("Category not found with id: " + reportRequest.getCategoryId()));
        }

        Report report = new Report();
        report.setReportIdentifier(reportRequest.getReportIdentifier());
        report.setStatus(status);
        report.setReporterUser(reporterUser);
        report.setAssignedByUser(assignedByUser);
        report.setAssignedToUser(assignedToUser);
        report.setCategory(category);
        report.setOfficeId(reportRequest.getOfficeId());
        report.setNote(reportRequest.getNote());

        MultipartFile imageFile = reportRequest.getImageFile();
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = imageUploadService.uploadImage(imageFile);
            report.setImageUrl(imageUrl);
        }

        Report savedReport = reportRepository.save(report);
        return mapToReportResponse(savedReport);
    }

    public Page<ReportResponse> getAllReports(Pageable pageable) {
        return reportRepository.findAll(pageable)
                .map(this::mapToReportResponse);
    }

    public List<ReportResponse> getAllReports() {
        List<Report> reports = reportRepository.findAll();
        return reports.stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    public ReportResponse getReportById(Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Report not found with id: " + id));
        return mapToReportResponse(report);
    }

    public ReportResponse getReportByIdentifier(String reportIdentifier) {
        Report report = reportRepository.findByReportIdentifier(reportIdentifier)
                .orElseThrow(() -> new NotFoundException("Report not found with identifier: " + reportIdentifier));
        return mapToReportResponse(report);
    }

    public List<ReportResponse> getReportsByStatusId(Long statusId) {
        List<Report> reports = reportRepository.findByStatus_statusId(statusId);
        return reports.stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    public List<ReportResponse> getReportsByReporterUserId(Long reporterUserId) {
        List<Report> reports = reportRepository.findByReporterUserId(reporterUserId);
        return reports.stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    public List<ReportResponse> getReportsByAssignedToUserId(Long assignedToUserId) {
        List<Report> reports = reportRepository.findByAssignedToUserId(assignedToUserId);
        return reports.stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    public List<ReportResponse> getReportsByCategoryId(Long categoryId) {
        List<Report> reports = reportRepository.findByCategory_categoryId(categoryId);
        return reports.stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    public ReportResponse updateReport(Long id, ReportRequest reportRequest) throws IOException {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Report not found with id: " + id));

        Status status = statusRepository.findById(reportRequest.getStatusId())
                .orElseThrow(() -> new NotFoundException("Status not found with id: " + reportRequest.getStatusId()));

        User reporterUser = null;
        if (reportRequest.getReporterUserId() != null) {
            reporterUser = userRepository.findById(reportRequest.getReporterUserId())
                    .orElseThrow(() -> new NotFoundException("Reporter User not found with id: " + reportRequest.getReporterUserId()));
        }

        User assignedByUser = null;
        if (reportRequest.getAssignedByUserId() != null) {
            assignedByUser = userRepository.findById(reportRequest.getAssignedByUserId())
                    .orElseThrow(() -> new NotFoundException("Assigned By User not found with id: " + reportRequest.getAssignedByUserId()));
        }

        User assignedToUser = null;
        if (reportRequest.getAssignedToUserId() != null) {
            assignedToUser = userRepository.findById(reportRequest.getAssignedToUserId())
                    .orElseThrow(() -> new NotFoundException("Assigned To User not found with id: " + reportRequest.getAssignedToUserId()));
        }

        Category category = null;
        if (reportRequest.getCategoryId() != null) {
            category = categoryRepository.findById(reportRequest.getCategoryId())
                    .orElseThrow(() -> new NotFoundException("Category not found with id: " + reportRequest.getCategoryId()));
        }

        report.setReportIdentifier(reportRequest.getReportIdentifier());
        report.setStatus(status);
        report.setReporterUser(reporterUser);
        report.setAssignedByUser(assignedByUser);
        report.setAssignedToUser(assignedToUser);
        report.setCategory(category);
        report.setOfficeId(reportRequest.getOfficeId());
        report.setNote(reportRequest.getNote());

        MultipartFile imageFile = reportRequest.getImageFile();
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = imageUploadService.uploadImage(imageFile);
            report.setImageUrl(imageUrl);
        }

        Report updatedReport = reportRepository.save(report);
        return mapToReportResponse(updatedReport);
    }

    public void deleteReport(Long id) {
        reportRepository.deleteById(id);
    }

    private ReportResponse mapToReportResponse(Report report) {
        Long statusId = (report.getStatus() != null) ? report.getStatus().getStatusId() : null;
        Long reporterUserId = (report.getReporterUser() != null) ? report.getReporterUser().getId() : null;
        Long assignedByUserId = (report.getAssignedByUser() != null) ? report.getAssignedByUser().getId() : null;
        Long assignedToUserId = (report.getAssignedToUser() != null) ? report.getAssignedToUser().getId() : null;
        Long categoryId = (report.getCategory() != null) ? report.getCategory().getCategoryId() : null;

        return new ReportResponse(report.getReportId(), report.getReportIdentifier(), statusId, reporterUserId, assignedByUserId, assignedToUserId, categoryId, report.getOfficeId(), report.getNote(), report.getImageUrl(), report.getCreatedAt());
    }
}
