package org.example.jpa_hibernate.entity.inheritance.single;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@DiscriminatorValue("CAR_SINGLE")
public class CarSingle extends TransportSingle {
    private int doors;
}
