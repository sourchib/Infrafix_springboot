package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatingResponse {
    private Long ratingId;
    private Integer score;
    private String comment;
    private OffsetDateTime createdAt;
}
