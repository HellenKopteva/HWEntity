package com.example.demo.entity.ManyToMany.HomeWorckMtM;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Instance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String author;
    private String genre;
    private int year;
    private Long type;

    @OneToMany(mappedBy = "instance")
    private Set<Extradition> extradition = new HashSet<>();
}
