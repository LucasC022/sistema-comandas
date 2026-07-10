package com.Lucas.restaurante.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "SECTOR")
public class Sector {

    @Column(nullable = false,
            unique = true,
            length = 10)
    private String nombre;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SECTOR_ID")
    private long idSector;

    @OneToMany(mappedBy = "MESA")
    private List<Mesa> mesas;

    public String getNombre(){
        return nombre;
    }

    public long getIdSector(){
        return idSector;
    }
}
