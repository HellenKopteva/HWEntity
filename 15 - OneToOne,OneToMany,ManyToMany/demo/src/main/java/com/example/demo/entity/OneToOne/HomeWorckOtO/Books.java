package com.example.demo.entity.OneToOne.HomeWorckOtO;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Name;
    private List<String> genres;
    private List<String> authors;

    @OneToOne
    @JoinColumn(
            name = "serie_id",
            referencedColumnName = "id",
            unique = true
    )
    private Serie serie;
}
