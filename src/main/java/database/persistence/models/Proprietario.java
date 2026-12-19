package database.persistence.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity

@Table(name = "proprietario")

public class Proprietario extends PanacheEntityBase {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    public String nome;
    public String cognome;

}
