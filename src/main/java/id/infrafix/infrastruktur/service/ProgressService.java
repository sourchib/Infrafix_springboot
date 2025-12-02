package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.ProgressRequest;
import id.infrafix.infrastruktur.dto.ProgressResponse;
import id.infrafix.infrastruktur.model.Assignment;
import id.infrafix.infrastruktur.model.Progress;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.model.User;
import id.infrafix.infrastruktur.repository.AssignmentRepository;
import id.infrafix.infrastruktur.repository.ProgressRepository;
import id.infrafix.infrastruktur.repository.StatusRepository;
import id.infrafix.infrastruktur.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final StatusRepository statusRepository;

    public ProgressResponse createProgress(ProgressRequest progressRequest) {
        Assignment assignment = assignmentRepository.findById(progressRequest.getAssignmentId())
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + progressRequest.getAssignmentId()));
        User actor = userRepository.findById(progressRequest.getActorId())
                .orElseThrow(() -> new RuntimeException("Actor user not found with id: " + progressRequest.getActorId()));
        Status statusTo = statusRepository.findById(progressRequest.getStatusToId())
                .orElseThrow(() -> new RuntimeException("Status (To) not found with id: " + progressRequest.getStatusToId()));

        Status statusFrom = null;
        if (progressRequest.getStatusFromId() != null) {
            statusFrom = statusRepository.findById(progressRequest.getStatusFromId())
                    .orElseThrow(() -> new RuntimeException("Status (From) not found with id: " + progressRequest.getStatusFromId()));
        }

        Progress progress = new Progress();
        progress.setAssignment(assignment);
        progress.setActor(actor);
        progress.setStatusFrom(statusFrom);
        progress.setStatusTo(statusTo);
        progress.setNote(progressRequest.getNote());
        progress.setAttachmentUrl(progressRequest.getAttachmentUrl());

        Progress savedProgress = progressRepository.save(progress);
        return mapToProgressResponse(savedProgress);
    }

    public Page<ProgressResponse> getAllProgress(Pageable pageable) {
        return progressRepository.findAll(pageable)
                .map(this::mapToProgressResponse);
    }

    public List<ProgressResponse> getAllProgress() {
        List<Progress> progressList = progressRepository.findAll();
        return progressList.stream()
                .map(this::mapToProgressResponse)
                .collect(Collectors.toList());
    }

    public ProgressResponse getProgressById(Long id) {
        Progress progress = progressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Progress not found with id: " + id));
        return mapToProgressResponse(progress);
    }

    public List<ProgressResponse> getProgressByAssignmentId(Long assignmentId) {
        List<Progress> progressList = progressRepository.findByAssignment_id(assignmentId);
        return progressList.stream()
                .map(this::mapToProgressResponse)
                .collect(Collectors.toList());
    }

    public List<ProgressResponse> getProgressByActorId(Long actorId) {
        List<Progress> progressList = progressRepository.findByActorId(actorId);
        return progressList.stream()
                .map(this::mapToProgressResponse)
                .collect(Collectors.toList());
    }

    public List<ProgressResponse> getProgressByStatusToId(Long statusToId) {
        List<Progress> progressList = progressRepository.findByStatusTo_statusId(statusToId);
        return progressList.stream()
                .map(this::mapToProgressResponse)
                .collect(Collectors.toList());
    }

    public ProgressResponse updateProgress(Long id, ProgressRequest progressRequest) {
        Progress progress = progressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Progress not found with id: " + id));

        Assignment assignment = assignmentRepository.findById(progressRequest.getAssignmentId())
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + progressRequest.getAssignmentId()));
        User actor = userRepository.findById(progressRequest.getActorId())
                .orElseThrow(() -> new RuntimeException("Actor user not found with id: " + progressRequest.getActorId()));
        Status statusTo = statusRepository.findById(progressRequest.getStatusToId())
                .orElseThrow(() -> new RuntimeException("Status (To) not found with id: " + progressRequest.getStatusToId()));

        Status statusFrom = null;
        if (progressRequest.getStatusFromId() != null) {
            statusFrom = statusRepository.findById(progressRequest.getStatusFromId())
                    .orElseThrow(() -> new RuntimeException("Status (From) not found with id: " + progressRequest.getStatusFromId()));
        }

        progress.setAssignment(assignment);
        progress.setActor(actor);
        progress.setStatusFrom(statusFrom);
        progress.setStatusTo(statusTo);
        progress.setNote(progressRequest.getNote());
        progress.setAttachmentUrl(progressRequest.getAttachmentUrl());

        Progress updatedProgress = progressRepository.save(progress);
        return mapToProgressResponse(updatedProgress);
    }

    public void deleteProgress(Long id) {
        progressRepository.deleteById(id);
    }

    private ProgressResponse mapToProgressResponse(Progress progress) {
        return new ProgressResponse(progress.getProgressId(), progress.getAssignment(), progress.getActor(), progress.getStatusFrom(), progress.getStatusTo(), progress.getNote(), progress.getAttachmentUrl(), progress.getCreatedAt());
    }
}
