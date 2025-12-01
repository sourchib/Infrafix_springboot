package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.AssignmentReportResponse;
import id.infrafix.infrastruktur.dto.AssignmentRequest;
import id.infrafix.infrastruktur.dto.AssignmentResponse;
import id.infrafix.infrastruktur.model.Assignment;
import id.infrafix.infrastruktur.model.Category;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.model.User;
import id.infrafix.infrastruktur.repository.AssignmentRepository;
import id.infrafix.infrastruktur.repository.CategoryRepository;
import id.infrafix.infrastruktur.repository.StatusRepository;
import id.infrafix.infrastruktur.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final StatusRepository statusRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public Page<AssignmentResponse> getAllAssignments(Pageable pageable) {
        return assignmentRepository.findAll(pageable)
                .map(this::convertToResponseDto);
    }

    public List<AssignmentResponse> getAllAssignments() {
        return assignmentRepository.findAll().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    public Optional<AssignmentResponse> getAssignmentById(Long assignment_id) {
        return assignmentRepository.findById(assignment_id)
                .map(this::convertToResponseDto);
    }

    public AssignmentResponse createAssignment(AssignmentRequest assignmentRequest) {
        Assignment assignment = convertToEntity(assignmentRequest);
        Assignment savedAssignment = assignmentRepository.save(assignment);
        return convertToResponseDto(savedAssignment);
    }

    public Optional<AssignmentResponse> updateAssignment(Long assignment_id, AssignmentRequest assignmentRequest) {
        return assignmentRepository.findById(assignment_id)
                .map(existingAssignment -> {
                    existingAssignment.setReport_id(assignmentRequest.getReport_id());
                    existingAssignment.setStatus_id(assignmentRequest.getStatus_id());
                    existingAssignment.setReporter_user_id(assignmentRequest.getReporter_user_id());
                    existingAssignment.setAssigned_by_user_id(assignmentRequest.getAssigned_by_user_id());
                    existingAssignment.setAssigned_to_user_id(assignmentRequest.getAssigned_to_user_id());
                    existingAssignment.setCategory_id(assignmentRequest.getCategory_id());
                    existingAssignment.setOffice_id(assignmentRequest.getOffice_id());
                    existingAssignment.setNote(assignmentRequest.getNote());
                    Assignment updatedAssignment = assignmentRepository.save(existingAssignment);
                    return convertToResponseDto(updatedAssignment);
                });
    }

    public boolean deleteAssignment(Long assignment_id) {
        if (assignmentRepository.existsById(assignment_id)) {
            assignmentRepository.deleteById(assignment_id);
            return true;
        }
        return false;
    }

    public List<AssignmentReportResponse> getAssignmentReport() {
        return assignmentRepository.findAll().stream()
                .map(assignment -> {
                    Status status = statusRepository.findById(assignment.getStatus_id().longValue())
                            .orElseThrow(() -> new RuntimeException("Status not found for id: " + assignment.getStatus_id()));
                    Category category = categoryRepository.findById(assignment.getCategory_id().longValue())
                            .orElseThrow(() -> new RuntimeException("Category not found for id: " + assignment.getCategory_id()));
                    User assignedToUser = userRepository.findById(assignment.getAssigned_to_user_id().longValue())
                            .orElseThrow(() -> new RuntimeException("User not found for id: " + assignment.getAssigned_to_user_id()));

                    return new AssignmentReportResponse(
                            assignment.getAssignment_id(),
                            assignment.getReport_id(),
                            assignment.getNote(),
                            category.getDescription(),
                            assignment.getCategory_id().longValue(),
                            assignment.getReporter_user_id().longValue(),
                            status.getStatusName(),
                            assignedToUser.getUsername(), // Assuming username is full_name for now
                            assignment.getCreated_at()
                    );
                })
                .collect(Collectors.toList());
    }

    private AssignmentResponse convertToResponseDto(Assignment assignment) {
        return new AssignmentResponse(
                assignment.getAssignment_id(),
                assignment.getReport_id(),
                assignment.getStatus_id(),
                assignment.getReporter_user_id(),
                assignment.getAssigned_by_user_id(),
                assignment.getAssigned_to_user_id(),
                assignment.getCategory_id(),
                assignment.getOffice_id(),
                assignment.getNote(),
                assignment.getCreated_at()
        );
    }

    private Assignment convertToEntity(AssignmentRequest assignmentRequest) {
        Assignment assignment = new Assignment();
        assignment.setReport_id(assignmentRequest.getReport_id());
        assignment.setStatus_id(assignmentRequest.getStatus_id());
        assignment.setReporter_user_id(assignmentRequest.getReporter_user_id());
        assignment.setAssigned_by_user_id(assignmentRequest.getAssigned_by_user_id());
        assignment.setAssigned_to_user_id(assignmentRequest.getAssigned_to_user_id());
        assignment.setCategory_id(assignmentRequest.getCategory_id());
        assignment.setOffice_id(assignmentRequest.getOffice_id());
        assignment.setNote(assignmentRequest.getNote());
        // created_at is automatically set by @CreationTimestamp
        return assignment;
    }
}
