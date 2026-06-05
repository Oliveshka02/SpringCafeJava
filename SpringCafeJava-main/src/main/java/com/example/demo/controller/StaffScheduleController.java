package com.example.demo.controller;
import com.example.demo.model.StaffSchedule;
import com.example.demo.service.StaffScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/schedule")
public class StaffScheduleController {

    private final StaffScheduleService scheduleService;

    @Autowired
    public StaffScheduleController(StaffScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public List<StaffSchedule> getAll() {
        return scheduleService.getAll();
    }

    @GetMapping("/staff/{staffId}")
    public List<StaffSchedule> getByStaff(@PathVariable Long staffId) {
        return scheduleService.getByStaff(staffId);
    }

    @PostMapping
    public StaffSchedule add(@RequestBody StaffSchedule schedule) {
        return scheduleService.add(schedule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        scheduleService.delete(id);
    }
}