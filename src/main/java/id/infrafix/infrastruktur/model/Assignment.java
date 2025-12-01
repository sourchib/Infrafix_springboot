package id.infrafix.infrastruktur.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignment_id;

    @Column(name = "report_id", unique = true, nullable = false, length = 10)
    private String report_id;

    @Column(name = "status_id", nullable = false)
    private Integer status_id;

    @Column(name = "reporter_user_id")
    private Integer reporter_user_id;

    @Column(name = "assigned_by_user_id")
    private Integer assigned_by_user_id;

    @Column(name = "assigned_to_user_id")
    private Integer assigned_to_user_id;

    @Column(name = "category_id")
    private Integer category_id;

    @Column(name = "office_id", length = 10)
    private String office_id;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @CreationTimestamp
    @Column(name = "created_at", columnDefinition = "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP")
    private Instant created_at;
}
