package com.dracosoft.modelo;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Videojuego> videojuegos;

    public Biblioteca() {
        this.videojuegos = new ArrayList<>();
    }

    public void agregarVideojuego(Videojuego videojuego) {
        if (videojuego != null) {
            videojuegos.add(videojuego);
        } else {
            System.out.println("Error: el videojuego no puede ser nulo.");
        }
    }

    public int obtenerCantidadVideojuegos() {
        return videojuegos.size();
    }

    public void eliminarVideojuego(Videojuego videojuego) {
        if (videojuego != null) {
            boolean eliminado = videojuegos.remove(videojuego);

            if (eliminado) {
                System.out.println("Videojuego eliminado correctamente.");
            } else {
                System.out.println("El videojuego no está en la biblioteca.");
            }
        } else {
            System.out.println("Error: el videojuego no puede ser nulo.");
        }
    }

    public void mostrarVideojuegos() {
        if (videojuegos.isEmpty()) {
            System.out.println("La biblioteca está vacía.");
        } else {
            for (Videojuego videojuego : videojuegos) {
                videojuego.mostrarInformacion();
            }
        }
    }

    public Videojuego buscarVideojuego(String nombre) {
        for (Videojuego videojuego : videojuegos) {
            if (videojuego.getNombre().equalsIgnoreCase(nombre)) {
                return videojuego;
            }
        }
        return null;
    }

    public void eliminarVideojuegoPorNombre(String nombre) {
        Videojuego videojuego = buscarVideojuego(nombre);

        if (videojuego != null) {
            eliminarVideojuego(videojuego);
        } else {
            System.out.println("Videojuego no encontrado.");
        }
    }

}