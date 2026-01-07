package com.example.demo.entity.ManyToMany.HomeWorckMtM;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Reader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "reader")
    private Set<Extradition> extradition = new HashSet<>();
}
