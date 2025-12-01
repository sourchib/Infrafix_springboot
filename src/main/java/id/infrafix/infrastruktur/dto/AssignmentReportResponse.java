package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentReportResponse {
    private Long id;
    private String reportNo;
    private String title;
    private String description;
    private Long categoryId;
    private Long citizenId;
    private String status;
    private String assigned;
    private Instant createdAt;
}
