package com.example.mariluna.postres.Entidades;
import java.time.LocalDate;

public class Reseña {

    // Atributos (Encapsulamiento)
    private int idResena;
    private String comentario;
    private int calificacion;
    private LocalDate fecha;

    // Constructor
    public Reseña(int idResena, String comentario, int calificacion, LocalDate fecha) {
        this.idResena = idResena;
        this.comentario = comentario;
        this.calificacion = calificacion;
        this.fecha = fecha;
    }

    // Método para mostrar información
    public void mostrarResena() {
        System.out.println("Id Reseña: " + idResena);
        System.out.println("Comentario: " + comentario);
        System.out.println("Calificación: " + calificacion);
        System.out.println("Fecha: " + fecha);
    }

    // Getters
    public int getIdResena() {
        return idResena;
    }

    public String getComentario() {
        return comentario;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    // Setters
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}