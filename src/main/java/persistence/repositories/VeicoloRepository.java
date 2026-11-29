package persistence.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import persistence.models.Veicolo;

import java.util.List;

@ApplicationScoped

public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {
    
    public List<Veicolo> FindByTarga(String targa) {
        return find("targa", targa).firstResult();
    }

}
