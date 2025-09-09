package org.example.jpa_hibernate.entity.inheritance.table_per_class;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
public class BikeTablePerClass extends TransportTablePerClass {
    private boolean hasCarrier;
    //будут созданы все поля в таблице, включая родительские
}
