package com.example.demo.service;
import com.example.demo.model.StaffSchedule;
import com.example.demo.repository.StaffScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StaffScheduleService {
    private final StaffScheduleRepository scheduleRepository;

    @Autowired
    public StaffScheduleService(StaffScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<StaffSchedule> getAll() {
        return scheduleRepository.findAll();
    }

    public List<StaffSchedule> getByStaff(Long staffId) {
        return scheduleRepository.findByStaffId(staffId);
    }

    public StaffSchedule add(StaffSchedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public void delete(Long id) {
        scheduleRepository.deleteById(id);
    }
}