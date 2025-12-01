package id.infrafix.infrastruktur.controller;

import id.infrafix.infrastruktur.dto.AssignmentReportResponse;
import id.infrafix.infrastruktur.dto.AssignmentRequest;
import id.infrafix.infrastruktur.dto.AssignmentResponse;
import id.infrafix.infrastruktur.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public ResponseEntity<Page<AssignmentResponse>> getAllAssignments(Pageable pageable) {
        Page<AssignmentResponse> assignments = assignmentService.getAllAssignments(pageable);
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentResponse> getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id)
                .map(assignmentResponse -> new ResponseEntity<>(assignmentResponse, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<AssignmentResponse> createAssignment(@RequestBody AssignmentRequest assignmentRequest) {
        AssignmentResponse createdAssignment = assignmentService.createAssignment(assignmentRequest);
        return new ResponseEntity<>(createdAssignment, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssignmentResponse> updateAssignment(@PathVariable Long id, @RequestBody AssignmentRequest assignmentRequest) {
        return assignmentService.updateAssignment(id, assignmentRequest)
                .map(updatedAssignment -> new ResponseEntity<>(updatedAssignment, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        if (assignmentService.deleteAssignment(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/report")
    public ResponseEntity<List<AssignmentReportResponse>> getAssignmentReport() {
        List<AssignmentReportResponse> report = assignmentService.getAssignmentReport();
        return new ResponseEntity<>(report, HttpStatus.OK);
    }
}
