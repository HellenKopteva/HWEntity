package com.example.demo.entity.OneToOne.HomeWorckOtO;

import com.example.demo.entity.OneToOne.second.Profile;
import jakarta.persistence.*;

@Entity
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "profile")
    private Books books;
}
