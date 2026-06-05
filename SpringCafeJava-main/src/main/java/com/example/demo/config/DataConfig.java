package com.example.demo.config;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataConfig {

    @Bean
    CommandLineRunner loadData(ProductRepository productRepository, StaffRepository staffRepository, ClientRepository clientRepository,
                               StaffScheduleRepository scheduleRepository, OrderRepository orderRepository) {
        return args -> {

            var espresso  = productRepository.save(new Product("Еспресо", "Espresso", 60.0, "drink"));
            var cappuccino = productRepository.save(new Product("Капучино", "Cappuccino", 80.0, "drink"));
            var latte  = productRepository.save(new Product("Латте", "Latte", 90.0, "drink"));
            var cake  = productRepository.save(new Product("Торт", "Cake", 120.0, "dessert"));
            var tiramisu  = productRepository.save(new Product("Тірамісу", "Tiramisu", 100.0, "dessert"));

            var ivan  = staffRepository.save(new Staff("Іван Петренко", "+380501234567", "Одеса", "Бариста"));
            var maria = staffRepository.save(new Staff("Марія Коваль", "+380672345678", "Одеса", "Кондитер"));
            var oleg  = staffRepository.save(new Staff("Олег Сидоренко", "+380993456789", "Одеса", "Офіціант"));

            var olena  = clientRepository.save(new Client("Олена Мороз", LocalDate.of(1998, 5, 14), "+380501111111", "Одеса", 5.0));
            var dmytro = clientRepository.save(new Client("Дмитро Лис", LocalDate.of(1990, 3, 22), "+380672222222", "Київ", 10.0));

            scheduleRepository.saveAll(List.of(
                    new StaffSchedule(null, ivan, LocalDate.of(2026, 4, 1), LocalTime.of(8, 0), LocalTime.of(16, 0)),
                    new StaffSchedule(null, oleg, LocalDate.of(2026, 4, 1), LocalTime.of(12, 0), LocalTime.of(20, 0))
            ));

            var order1 = new Order();
            order1.setClient(olena);
            order1.setStaff(oleg);
            var item1 = new OrderItem(null, order1, espresso, 2);
            var item2 = new OrderItem(null, order1, tiramisu, 1);
            order1.setItems(List.of(item1, item2));
            orderRepository.save(order1);

            var order2 = new Order();
            order2.setClient(dmytro);
            order2.setStaff(oleg);
            var item3 = new OrderItem(null, order2, cappuccino, 1);
            var item4 = new OrderItem(null, order2, cake, 2);
            order2.setItems(List.of(item3, item4));
            orderRepository.save(order2);
        };
    }
}
