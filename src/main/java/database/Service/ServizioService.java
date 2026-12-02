package database.Service;

import database.persistence.models.Proprietario;
import database.persistence.models.Servizio;

import database.persistence.models.Veicolo;
import database.persistence.repositories.PoprietarioRepository;
import database.persistence.repositories.ServizioRepository;
import database.persistence.repositories.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped

public class ServizioService {
    @Inject
    ServizioRepository servizioRepository;

    @Inject
    VeicoloRepository veicoloRepository;

    @Inject
    PoprietarioRepository poprietarioRepository;

    public List<Servizio> getStoricoByTarga(String targa) {
        if (veicoloRepository.FindByTarga(targa) == null) {
            throw new NotFoundException("Veicolo non trovato");
        }
        return servizioRepository.findByTarga(targa);
    }

    public List<Servizio> getPresenti() {
        return servizioRepository.findPresenti();
    }

    public List<Servizio> getByPresentiAlGiorno(LocalDate giorno) {
        return servizioRepository.findByPresentiAlGiorno(giorno);
    }

    @Transactional
    public Servizio nuovoVeicolo(String targa, String cognome, String nome) {
        Veicolo veicolo = veicoloRepository.FindByTarga(targa);

     if (veicolo == null) {
        Proprietario proprietario = new Proprietario();
        proprietario.nome = nome;
        proprietario.cognome = cognome;
        poprietarioRepository.persist(proprietario);

        veicolo = new Veicolo();
        veicolo.targa = targa;
        veicolo.proprietario = proprietario;
        veicoloRepository.persist(veicolo);
    } else if (servizioRepository.findAperto(veicolo.id) != null) {

        throw new RuntimeException("Il veicolo è già presente in officina:" + targa);
    }
    Servizio servizio = new Servizio();
    servizio.veicolo = veicolo;
        servizioRepository.persist(servizio);
        return servizio;

    }


    @Transactional
    public Servizio cambiaStato (Integer idServizio, String nuovoStato) {
        Servizio servizio = servizioRepository.findById(idServizio);

        if (servizio == null) {
            throw new RuntimeException("Servizio non trovato");
        }

        if (servizio.stato.equals("ritirato" ))
            {
            throw new RuntimeException("Il servizio è già ritirato");
        }
        List <String> ordine= List.of ("arrivato", "accettato", "in_lavorazione", "pronto", "ritirato");

        int posizioneAttuale = ordine.indexOf(servizio.stato);

        int posizioneNuova = ordine.indexOf(nuovoStato);

        if (posizioneNuova != posizioneAttuale + 1) {
            throw new RuntimeException("Passaggio di stato non valido");
        }
        servizio.stato = nuovoStato;

        if (nuovoStato.equals ("in_lavorazione")) {
            servizio.dataInizioLavorazione = LocalDateTime.now();
        }

        if(nuovoStato.equals ("pronto")) {
            servizio.dataFineLavorazione = LocalDateTime.now();
        }

        if(nuovoStato.equals ("ritirato")) {
            servizio.dataRitiro = LocalDateTime.now();
        }
        return servizio;
    }
    }
