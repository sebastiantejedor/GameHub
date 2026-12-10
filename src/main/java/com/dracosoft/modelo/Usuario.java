package com.dracosoft.modelo;

public class Usuario {

    private String nombre;
    private Videojuego videojuegoFavorito;
    private Biblioteca biblioteca;


    public Usuario(String nombre, Videojuego videojuegoFavorito) {
        this.nombre = nombre;
        this.videojuegoFavorito = videojuegoFavorito;
        this.biblioteca = new Biblioteca();
    }

    public String mostrarPerfil() {
        return "Usuario: " + nombre + ", Videojuego Favorito: " + videojuegoFavorito.getNombre();
    }

    public void cambiarVideojuegoFavorito(Videojuego nuevoVideojuego) {
        if (nuevoVideojuego != null) {
            this.videojuegoFavorito = nuevoVideojuego;
        } else {
            System.out.println("Error: el videojuego no puede ser nulo.");
        }
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }


}