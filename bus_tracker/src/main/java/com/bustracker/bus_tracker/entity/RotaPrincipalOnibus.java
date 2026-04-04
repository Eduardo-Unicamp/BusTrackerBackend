package com.bustracker.bus_tracker.entity;

import jakarta.persistence.*;
import org.locationtech.jts.geom.LineString;

@Entity
@Table(name = "rota_oficial")
public class RotaPrincipalOnibus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeRota;


    @Column(columnDefinition = "geometry(LineString,4326)")
    private LineString caminho;

    //getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeRota() { return nomeRota; }
    public void setNomeRota(String nomeRota) { this.nomeRota = nomeRota; }

    public LineString getCaminho() { return caminho; }
    public void setCaminho(LineString caminho) { this.caminho = caminho; }
}