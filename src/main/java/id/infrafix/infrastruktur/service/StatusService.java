package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.StatusRequest;
import id.infrafix.infrastruktur.dto.StatusResponse;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.repository.StatusRepository;
import id.infrafix.infrastruktur.handler.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository statusRepository;

    public StatusResponse createStatus(StatusRequest statusRequest) {
        Status status = new Status();
        status.setStatusName(statusRequest.getStatusName());
        status.setDescription(statusRequest.getDescription());
        Status savedStatus = statusRepository.save(status);
        return mapToStatusResponse(savedStatus);
    }

    public List<StatusResponse> getAllStatuses() {
        List<Status> statuses = statusRepository.findAll();
        return statuses.stream()
                .map(this::mapToStatusResponse)
                .collect(Collectors.toList());
    }

    public StatusResponse getStatusById(Long id) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Status not found with id: " + id));
        return mapToStatusResponse(status);
    }

    public StatusResponse updateStatus(Long id, StatusRequest statusRequest) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Status not found with id: " + id));

        status.setStatusName(statusRequest.getStatusName());
        status.setDescription(statusRequest.getDescription());

        Status updatedStatus = statusRepository.save(status);
        return mapToStatusResponse(updatedStatus);
    }

    public void deleteStatus(Long id) {
        statusRepository.deleteById(id);
    }

    private StatusResponse mapToStatusResponse(Status status) {
        return new StatusResponse(status.getStatusId(), status.getStatusName(), status.getDescription(), status.getCreatedAt());
    }
}
