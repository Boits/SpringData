package org.example.jpa_hibernate.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.Cascade;

@Data
@Entity(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String product;

    @JsonIgnore
    @ToString.Exclude // Исключаем User из toString()
    @ManyToOne
    @JoinColumn(name = "user_id") // Внешний ключ user_id в таблице orders
    private User user;
}
