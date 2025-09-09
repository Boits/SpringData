package org.example.jpa_hibernate.entity.inheritance.table_per_class;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class TransportTablePerClass {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String model;
}
