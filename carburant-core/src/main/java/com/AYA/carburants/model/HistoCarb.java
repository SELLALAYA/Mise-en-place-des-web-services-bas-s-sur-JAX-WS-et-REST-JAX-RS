package com.AYA.carburants.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "histo_carb")
@Getter @Setter @NoArgsConstructor
public class HistoCarb {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "station_id")
    private Station station;

    @ManyToOne(optional = false) @JoinColumn(name = "carburant_id")
    private Carburant carburant;

    @Temporal(TemporalType.DATE) @Column(name = "date_prix")
    private Date datePrix;

    private double prix;
}