package org.example.jpa_hibernate.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String street;

    @JsonIgnore
    @ToString.Exclude // Исключаем User из toString()
    @OneToOne(mappedBy = "address")
    // mappedBy указывает, что связь FK у address в Классе User
    // что помогает избежать дублирования внешнего ключа в базе данных.
    private User user;

}
