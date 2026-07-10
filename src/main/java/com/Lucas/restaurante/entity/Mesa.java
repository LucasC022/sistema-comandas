package com.Lucas.restaurante.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MESA")
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MESA")
    private long id;

    @ManyToMany
    @JoinColumn(name = "SECTOR_ID")
    private Sector sector;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Enumerated(EnumType.STRING)
    private EstadoMesa estado;

    @ManyToOne
    @Column(nullable = true)
    private Mesa idMesaUnion;

    @OneToOne
    @Column(nullable = true)
    private Usuario idUsuarioBloqueo;

}
