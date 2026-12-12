package database.persistence.resources;

import database.Service.ExcelService;
import database.Service.ServizioService;
import database.persistence.dto.NuovoVeicoloRequest;
import database.persistence.models.Servizio;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

    @Path("veicoli")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)

    public class VeicoloResource {
        @Inject
        ExcelService excelService;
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
    @GET
    @Path("presenti/excel")
    @Produces("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
        public Response esportapresenti() throws IOException{
        byte[] file = excelService.esportaPresenti();
        return Response.ok(file).header("Content-Disposition", "attachment; filename=\"presenti.xlsx\"").build();
    }
}
