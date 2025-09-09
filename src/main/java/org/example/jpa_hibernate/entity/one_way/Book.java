package org.example.jpa_hibernate.entity.one_way;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "page_id") //FK page_id создастся в Book
    private Page page;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "book_id") //FK book_id, создастся в таблице Author
    private List<Author> authors = new ArrayList<>();

}
