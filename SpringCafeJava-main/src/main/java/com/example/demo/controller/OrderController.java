package com.example.demo.controller;
import com.example.demo.model.Order;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAll() {
        return orderService.getAll();
    }

    @GetMapping("/client/{clientId}")
    public List<Order> getByClient(@PathVariable Long clientId) {
        return orderService.getByClient(clientId);
    }

    @GetMapping("/staff/{staffId}")
    public List<Order> getByStaff(@PathVariable Long staffId) {
        return orderService.getByStaff(staffId);
    }

    @PostMapping
    public Order add(@RequestBody Order order) {
        return orderService.add(order);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        orderService.delete(id);
    }
}
