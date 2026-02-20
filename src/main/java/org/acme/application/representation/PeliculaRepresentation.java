package org.acme.application.representation;

public class PeliculaRepresentation {
    private long id;
    private String titulo;
    private String descripcion;
    private Double puntuacion;

    public PeliculaRepresentation() {
    }

    public PeliculaRepresentation(long id, String titulo, String descripcion, Double puntuacion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.puntuacion = puntuacion;
    }

    public long getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Double getPuntuacion() {
        return puntuacion;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setPuntuacion(Double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public void SetId(long id) {
        this.id = id;
    }
}