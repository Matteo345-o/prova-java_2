package database.persistence.resources;

import database.Service.ServizioService;
import database.persistence.dto.NuovoVeicoloRequest;
import database.persistence.models.Servizio;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;
import java.util.List;

    @Path("veicoli")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)

    public class VeicoloResource {
    @Inject
    ServizioService servizioService;
    @GET
    @Path("presenti")
    public List<Servizio> getPresenti(){

    return servizioService.getPresenti();
}
    @POST
     public Servizio nuovoVeicolo(NuovoVeicoloRequest richiesta) {
        return servizioService.nuovoVeicolo(richiesta.targa(), richiesta.cognome(), richiesta.nome());
    }
    @GET
    @Path("{targa}/storico")
    public List<Servizio> getStorico(@PathParam("targa") String targa){
        return servizioService.getStoricoByTarga(targa);
    }
    @GET
    @Path("presenti/{giorno}")
    public List<Servizio> getPresentiAlGiorno(@PathParam("giorno") LocalDate giorno){
        return servizioService.getByPresentiAlGiorno(giorno);
    }
}
