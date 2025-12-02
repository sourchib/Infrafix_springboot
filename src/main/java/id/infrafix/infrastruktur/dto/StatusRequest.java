package id.infrafix.infrastruktur.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatusRequest {
    @NotBlank(message = "Status name is mandatory")
    private String statusName;
    private String description;
}
