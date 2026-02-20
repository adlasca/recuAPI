package org.acme.interfaces;

import java.util.List;

import org.acme.application.PeliculaService;
import org.acme.application.representation.PeliculaRepresentation;
import org.acme.domain.Pelicula;

import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/peliculas")
@ApplicationScoped
public class PeliculaResource {

    @Inject
    PeliculaService peliculaService;

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public List<PeliculaRepresentation> obtenerTodasLasPeliculas() {
        System.out.println("Obteniendo todas las películas...");
        return peliculaService.obtenerTodasLasPeliculas();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public PeliculaRepresentation obtenerPeliculaPorId(long id) {
        return peliculaService.obtenerPeliculaPorId(id);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public void eliminarPelicula( @PathParam("id") long id) {
        peliculaService.eliminarPelicula(id);
    }

    @PATCH
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public void actualizarParcialPelicula(Long id, PeliculaRepresentation peliculaRepresentation) {
        peliculaService.actualizarParcialPelicula(id, peliculaRepresentation);
    }

    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public void actualizarPelicula(Long id, PeliculaRepresentation peliculaRepresentation) {
        peliculaService.actualizarPelicula(id, peliculaRepresentation);
    }

    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public void crearPelicula(Pelicula pelicula) {
        peliculaService.crearPelicula(pelicula);
    }

}
