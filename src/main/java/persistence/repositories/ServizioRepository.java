package persistence.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import persistence.models.Servizio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped

public class ServizioRepository  implements PanacheRepositoryBase<Servizio, Integer > {

    public List<Servizio> findPresenti() {

        return list ("stato <> ?1, ritirato");
    }

    public List<Servizio> findStoricoByVeicolo(Integer veicoloId) {
        return list ("veicolo.id = ?1 order by dataIngresso desc", veicoloId);
    }

    public List<Servizio> findByTarga(Integer targa) {
        return list ("veicolo.targa = ?1 order by dataIngresso desc", targa);
    }

    public List<Servizio> findByPresentiAlGiorno (LocalDate giorno) {
        LocalDateTime inizioGiorno = giorno.atStartOfDay();
        LocalDateTime inizioGiornoDopo = giorno.plusDays(1).atStartOfDay();
            return list(
                "dataIngresso< ?1 and (dataRitiro is null or dataRitiro >=2 )",
                inizioGiornoDopo,  inizioGiorno
            );
    }
}
