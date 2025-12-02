package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportResponse {
    private Long reportId;
    private String reportIdentifier;
    private Long statusId;
    private Long reporterUserId;
    private Long assignedByUserId;
    private Long assignedToUserId;
    private Long categoryId;
    private String officeId;
    private String note;
    private String imageUrl;
    private OffsetDateTime createdAt;
}
