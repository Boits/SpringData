package org.example.jpa_hibernate.entity;

import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "users")
public class User {

//2 - использование последовательности для генерации id
//2 - @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
//2 - @SequenceGenerator(name = "user_seq", sequenceName = "user_sequence", allocationSize = 1)

//3 - используется отдельная таблица id_gen для хранения
//3 - @GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen")
//3 - @TableGenerator(name = "user_gen", table = "id_gen", pkColumnName = "gen_name",
//        valueColumnName = "gen_value", pkColumnValue = "user_id", allocationSize = 1)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String role;

    @OneToOne(cascade = CascadeType.ALL)
    //Применяет все каскадные типы: PERSIST, MERGE, REMOVE, REFRESH, DETACH
    @JoinColumn(name = "address_id", referencedColumnName = "id") //FK
    //or
    // @OneToOne
    // @JoinColumn(name = "address_id") // FK
    private Address address;


    @OneToMany(mappedBy = "user", //mappedBy указывает, что FK у user в классе Order
            cascade = CascadeType.ALL)
//            fetch = FetchType.EAGER)
//    @Fetch(FetchMode.SUBSELECT)
    private List<Order> orders = new ArrayList<>();
}

