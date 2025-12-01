package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import id.infrafix.infrastruktur.model.Category;
import id.infrafix.infrastruktur.model.Status;
import id.infrafix.infrastruktur.model.User;
import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportResponse {
    private Long reportId;
    private String reportIdentifier;
    private Status status;
    private User reporterUser;
    private User assignedByUser;
    private User assignedToUser;
    private Category category;
    private String officeId;
    private String note;
    private OffsetDateTime createdAt;
}
