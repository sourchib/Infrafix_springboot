package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatusResponse {
    private Long statusId;
    private String statusName;
    private String description;
    private OffsetDateTime createdAt;
}
