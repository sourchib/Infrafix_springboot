package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportRequest {
    private String reportIdentifier;
    private Long statusId;
    private Long reporterUserId;
    private Long assignedByUserId;
    private Long assignedToUserId;
    private Long categoryId;
    private String officeId;
    private String note;
}
