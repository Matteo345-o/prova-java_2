package database.persistence.repositories;


import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import database.persistence.models.Proprietario;

import java.util.List;

@ApplicationScoped

public class PoprietarioRepository implements PanacheRepositoryBase<Proprietario, Integer> {

    public List<Proprietario> findByCognome (String cognome){

        return list("cognome", cognome);
    }
    public List<Proprietario> findByNome (String nome){
        return list("nome", nome);
    }

}
