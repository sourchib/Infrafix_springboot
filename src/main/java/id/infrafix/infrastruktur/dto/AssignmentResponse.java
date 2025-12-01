package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentResponse {
    private Long assignment_id;
    private String report_id;
    private Integer status_id;
    private Integer reporter_user_id;
    private Integer assigned_by_user_id;
    private Integer assigned_to_user_id;
    private Integer category_id;
    private String office_id;
    private String note;
    private Instant created_at;
}
