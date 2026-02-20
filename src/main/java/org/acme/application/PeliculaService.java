package org.acme.application;

import java.util.List;

import org.acme.application.representation.PeliculaRepresentation;
import org.acme.domain.Pelicula;
import org.acme.infraestructures.PeliculaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PeliculaService {

    @Inject
    private PeliculaRepository peliculaRepository;

    @Transactional
    public void crearPelicula(Pelicula pelicula) {
        peliculaRepository.persist(pelicula);
    }

    @Transactional
    public void eliminarPelicula(long id) {
        peliculaRepository.deleteById(id);
    }

    @Transactional
    public void actualizarPelicula(Long id, PeliculaRepresentation peliculaRepresentation) {
        Pelicula pelicula = peliculaRepository.findById(id);
        if (pelicula != null) {
            pelicula.setTitulo(peliculaRepresentation.getTitulo());
            pelicula.setDescripcion(peliculaRepresentation.getDescripcion());
            pelicula.setPuntuacion(peliculaRepresentation.getPuntuacion());
            peliculaRepository.persist(pelicula);
        }
    }

    @Transactional
    public void actualizarParcialPelicula(Long id, PeliculaRepresentation peliculaRepresentation) {
        Pelicula pelicula = peliculaRepository.findById(id);
        if (pelicula != null) {
            if (peliculaRepresentation.getTitulo() != null) {
                pelicula.setTitulo(peliculaRepresentation.getTitulo());
            }
            if (peliculaRepresentation.getDescripcion() != null) {
                pelicula.setDescripcion(peliculaRepresentation.getDescripcion());
            }
            if (peliculaRepresentation.getPuntuacion() != null) {
                pelicula.setPuntuacion(peliculaRepresentation.getPuntuacion());
            }
            peliculaRepository.persist(pelicula);
        }
    }

    public List<PeliculaRepresentation> obtenerTodasLasPeliculas() {
        List<Pelicula> peliculas = peliculaRepository.listAll();
        return peliculas.stream().map(this::toPeliculaR).toList();
    }

    public PeliculaRepresentation obtenerPeliculaPorId(long id) {
        Pelicula peliculaEntity = peliculaRepository.findById(id);
        if (peliculaEntity != null) {
            return toPeliculaR(peliculaEntity);
        }
        return null;
    }

    public PeliculaRepresentation toPeliculaR(Pelicula pelicula) {
        return new PeliculaRepresentation(pelicula.getId(), pelicula.getTitulo(), pelicula.getDescripcion(),
                pelicula.getPuntuacion());
    }

}
