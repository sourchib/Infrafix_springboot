package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.StatusRequest;
import id.infrafix.infrastruktur.dto.StatusResponse;
import id.infrafix.infrastruktur.service.StatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statuses")
@RequiredArgsConstructor
public class StatusController {

    private final StatusService statusService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StatusResponse createStatus(@RequestBody StatusRequest statusRequest) {
        return statusService.createStatus(statusRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<StatusResponse> getAllStatuses() {
        return statusService.getAllStatuses();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StatusResponse getStatusById(@PathVariable Long id) {
        return statusService.getStatusById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StatusResponse updateStatus(@PathVariable Long id, @RequestBody StatusRequest statusRequest) {
        return statusService.updateStatus(id, statusRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStatus(@PathVariable Long id) {
        statusService.deleteStatus(id);
    }
}
