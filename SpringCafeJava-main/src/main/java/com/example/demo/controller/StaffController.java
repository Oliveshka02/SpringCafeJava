package com.example.demo.controller;
import com.example.demo.model.Staff;
import com.example.demo.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService staffService;

    @Autowired
    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping
    public List<Staff> getAll() {
        return staffService.getAll();
    }

    @GetMapping("/baristas")
    public List<Staff> getBaristas() {
        return staffService.getBaristas();
    }

    @GetMapping("/waiters")
    public List<Staff> getWaiters() {
        return staffService.getWaiters();
    }

    @PostMapping
    public Staff add(@RequestBody Staff staff) {
        return staffService.add(staff);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        staffService.delete(id);
    }
}