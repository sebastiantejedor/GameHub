package com.dracosoft.modelo;

public class Videojuego {
    private String nombre;
    private String desarrollador;
    private String genero;
    private double precio;
    private int anioLanzamiento;
    private boolean jugable;

    public Videojuego(
            String nombre,
            String desarrollador,
            String genero,
            double precio,
            int anioLanzamiento,
            boolean jugable
    ) {

        this.nombre = nombre;
        this.desarrollador = desarrollador;
        this.genero = genero;
        this.precio = precio;
        this.anioLanzamiento = anioLanzamiento;
        this.jugable = jugable;

    }

    public String getNombre() {
        return nombre;
    }
    public String getDesarrollador() {
        return desarrollador;
    }
    public String getGenero() {
        return genero;
    }
    public double getPrecio() {
        return precio;
    }
    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }
    public boolean isJugable() {
        return jugable;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public void setDesarrollador(String desarrollador) {
        this.desarrollador = desarrollador;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }
    public void setJugable(boolean jugable) {
        this.jugable = jugable;
    }

}
