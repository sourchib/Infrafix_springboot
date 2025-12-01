package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.ProgressRequest;
import id.infrafix.infrastruktur.dto.ProgressResponse;
import id.infrafix.infrastruktur.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProgressResponse createProgress(@RequestBody ProgressRequest progressRequest) {
        return progressService.createProgress(progressRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ProgressResponse> getAllProgress(Pageable pageable) {
        return progressService.getAllProgress(pageable);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<ProgressResponse> getAllProgressNonPaginated() {
        return progressService.getAllProgress();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProgressResponse getProgressById(@PathVariable Long id) {
        return progressService.getProgressById(id);
    }

    @GetMapping("/assignment/{assignmentId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProgressResponse> getProgressByAssignmentId(@PathVariable Long assignmentId) {
        return progressService.getProgressByAssignmentId(assignmentId);
    }

    @GetMapping("/actor/{actorId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProgressResponse> getProgressByActorId(@PathVariable Long actorId) {
        return progressService.getProgressByActorId(actorId);
    }

    @GetMapping("/statusTo/{statusToId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProgressResponse> getProgressByStatusToId(@PathVariable Long statusToId) {
        return progressService.getProgressByStatusToId(statusToId);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProgressResponse updateProgress(@PathVariable Long id, @RequestBody ProgressRequest progressRequest) {
        return progressService.updateProgress(id, progressRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProgress(@PathVariable Long id) {
        progressService.deleteProgress(id);
    }
}
