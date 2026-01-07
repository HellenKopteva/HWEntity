package com.example.demo.entity.ManyToMany.HomeWorckMtM;

import com.example.demo.entity.OneToMany.HomeWorckOtM.Types;
import com.example.demo.entity.OneToMany.first.Author;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Extradition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime data;

    @ManyToOne
    @JoinColumn(name = "instance_id")
    private Instance instance;

    @ManyToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;

    @ManyToOne  // mnoqo kniq -> odin avtor
    @JoinColumn(name = "types_id",referencedColumnName = "id")//FK kolonka pod nazvaniem author_id
    private Types types;
}
