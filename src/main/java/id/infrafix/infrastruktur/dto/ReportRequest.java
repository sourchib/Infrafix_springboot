package id.infrafix.infrastruktur.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportRequest {
    @NotBlank(message = "Report identifier is mandatory")
    @Size(max = 10, message = "Report identifier cannot exceed 10 characters")
    private String reportIdentifier;
    @NotNull(message = "Status ID is mandatory")
    private Long statusId;
    private Long reporterUserId;
    private Long assignedByUserId;
    private Long assignedToUserId;
    @NotNull(message = "Category ID is mandatory")
    private Long categoryId;
    @Size(max = 100, message = "Office ID cannot exceed 100 characters")
    private String officeId;
    private String note;
    private MultipartFile imageFile;
}
