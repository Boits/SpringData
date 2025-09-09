package org.example.jpa_hibernate.entity.inheritance.single;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@DiscriminatorValue("BIKE_SINGLE")
public class BikeSingle extends TransportSingle {
    private boolean hasCarrier;
}
