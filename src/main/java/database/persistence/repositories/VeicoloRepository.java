package database.persistence.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import database.persistence.models.Veicolo;



@ApplicationScoped

public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {

    public Veicolo FindByTarga(String targa) {
        return find("targa", targa).firstResult();
    }

}
