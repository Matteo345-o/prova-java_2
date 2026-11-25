package persistence.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity

@Table(name = "Veicolo")

public class Veicolo extends PanacheEntityBase {
}
