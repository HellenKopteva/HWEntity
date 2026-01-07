package com.example.demo.entity.OneToMany.HomeWorckOtM;

import com.example.demo.entity.ManyToMany.HomeWorckMtM.Instance;
import com.example.demo.entity.OneToMany.first.Book;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Types {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "instance")
    private List<Instance> instance = new ArrayList<>();
}
