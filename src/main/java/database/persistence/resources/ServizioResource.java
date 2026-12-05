package database.persistence.resources;

import database.persistence.dto.CambioStatoRequest;
import database.persistence.models.Servizio;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path(("servizi"))
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServizioResource {
    @Inject
    ServizioResource servizioResource;
    @PUT
    @Path("{id}/stato")
    public Servizio cambiaStato(@PathParam("id") Integer id, CambioStatoRequest richiesta) {
        return servizioResource.cambiaStato(id, richiesta);
    }
}
