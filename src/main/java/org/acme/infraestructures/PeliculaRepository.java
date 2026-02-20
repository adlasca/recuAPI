package org.acme.infraestructures;

import jakarta.enterprise.context.ApplicationScoped;

import org.acme.domain.Pelicula;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

@ApplicationScoped
public class PeliculaRepository implements PanacheRepositoryBase<Pelicula, Long> {
    
}
