package database.persistence.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity

@Table(name= "servizio")

public class Servizio extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    public Integer id;

    @ManyToOne
    @JoinColumn(name = "veicolo")
    public Veicolo veicolo;

    public String stato = "arrivato";

    @Column(name= "data_ingresso")
    public LocalDateTime dataIngresso = LocalDateTime.now();

    @Column(name = "data_inizio_lavorazione")
    public LocalDateTime dataInizioLavorazione;

    @Column(name = "data_fine_lavorazione")
    public LocalDateTime dataFineLavorazione;

    @Column(name = "data_ritiro")
    public LocalDateTime dataRitiro;

}
