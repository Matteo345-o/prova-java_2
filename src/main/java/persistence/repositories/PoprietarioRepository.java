package persistence.repositories;


import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import persistence.models.Proprietario;

import java.util.List;

@ApplicationScoped

public class PoprietarioRepository implements PanacheRepositoryBase<Proprietario, Integer> {

    public List<Proprietario> findByCognome (String cognome){

        return list("cognome", cognome);
    }

}
