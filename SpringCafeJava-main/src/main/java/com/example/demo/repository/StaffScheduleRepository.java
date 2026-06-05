package com.example.demo.repository;
import com.example.demo.model.StaffSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StaffScheduleRepository extends JpaRepository<StaffSchedule, Long> {
    List<StaffSchedule> findByStaffId(Long staffId);
}
