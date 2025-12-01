package id.infrafix.infrastruktur.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentRequest {
    private String report_id;
    private Integer status_id;
    private Integer reporter_user_id;
    private Integer assigned_by_user_id;
    private Integer assigned_to_user_id;
    private Integer category_id;
    private String office_id;
    private String note;
}
