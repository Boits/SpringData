package org.example.jpa_hibernate.entity.inheritance.joined;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Car extends Transport {
    private int doors;
    //содержит FK на id в Transport
}