package org.example.jpa_hibernate.entity.inheritance.table_per_class;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class CarTablePerClass extends TransportTablePerClass {
    private int doors;
    //будут созданы все поля в таблице, включая родительские
}