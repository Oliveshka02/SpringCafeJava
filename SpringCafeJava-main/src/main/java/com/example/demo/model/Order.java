package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id",
            foreignKey = @ForeignKey(foreignKeyDefinition =
                    "FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE SET NULL"))
    private Client client;

    @ManyToOne
    @JoinColumn(name = "staff_id",
            foreignKey = @ForeignKey(foreignKeyDefinition =
                    "FOREIGN KEY (staff_id) REFERENCES staff(id) ON DELETE SET NULL"))
    private Staff staff;

    private LocalDateTime orderDatetime = LocalDateTime.now();

    //видалення Order = видалення всіх його позицій
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<OrderItem> items;
}