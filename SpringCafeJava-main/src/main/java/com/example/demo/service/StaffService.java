package com.example.demo.service;
import com.example.demo.model.Staff;
import com.example.demo.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StaffService {
    private final StaffRepository staffRepository;

    @Autowired
    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    public List<Staff> getAll() {
        return staffRepository.findAll();
    }

    public List<Staff> getBaristas() {
        return staffRepository.findByPosition("Бариста");
    }

    public List<Staff> getWaiters() {
        return staffRepository.findByPosition("Офіціант");
    }

    public Staff add(Staff staff) {
        return staffRepository.save(staff);
    }

    public void delete(Long id) {
        staffRepository.deleteById(id);
    }
}