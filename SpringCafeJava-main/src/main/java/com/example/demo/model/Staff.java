package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "staff")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String phone;
    private String address;
    private String position;

    public Staff(String fullName, String phone, String address, String position) {
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.position = position;
    }
}
