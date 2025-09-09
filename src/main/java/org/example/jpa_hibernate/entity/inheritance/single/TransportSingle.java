package org.example.jpa_hibernate.entity.inheritance.single;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_type", discriminatorType = DiscriminatorType.STRING)
public class TransportSingle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String model;

    // одна таблица transport_single со всеми данными
    // дополнительно создается vehicle_type поле, которое указывает какому наследнику принадлежит
}

