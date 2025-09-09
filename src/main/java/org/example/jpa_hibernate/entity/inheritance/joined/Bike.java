package org.example.jpa_hibernate.entity.inheritance.joined;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
public class Bike extends Transport {
    private boolean hasCarrier;
    //содержит FK на id в Transport
}
