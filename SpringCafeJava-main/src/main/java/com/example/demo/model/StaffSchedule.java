package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "staff_schedule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StaffSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //видалення Staff = видалення його розкладу
    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = false,
            foreignKey = @ForeignKey(foreignKeyDefinition =
                    "FOREIGN KEY (staff_id) REFERENCES staff(id) ON DELETE CASCADE"))
    private Staff staff;

    private LocalDate workDate;
    private LocalTime shiftStart;
    private LocalTime shiftEnd;
}