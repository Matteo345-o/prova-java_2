package database.persistence.resources;

import database.Service.ServizioService;
import database.persistence.models.Servizio;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

    @Path("veicoli")
    @Produces(MediaType.APPLICATION_JSON)

    public class VeicoloResource {
    @Inject
    ServizioService servizioService;
    @GET
    @Path("presenti")
    public List<Servizio> getPresenti(){

    return servizioService.getPresenti();
}

}
