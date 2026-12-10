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

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            double descuento = precio * porcentaje / 100;
            precio = precio - descuento;
        } else {
            System.out.println("Error: el descuento debe estar entre 0 y 100.");
        }
    }

    public double calcularPrecioConDescuento(double porcentaje) {

        double descuento = precio * porcentaje / 100;

        return precio - descuento;

    }

    public boolean esGratis() {
        return precio == 0;
    }

    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Género: " + genero);
        System.out.println("Precio: " + precio);
        System.out.println("Año de lanzamiento: " + anioLanzamiento);
        System.out.println("¿Es jugable?: " + jugable);

    }

    public void setNombre(String nombre) {

        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: el nombre no puede estar vacío.");
        }

    }

    public void setPrecio(double precio) {

        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: el precio no puede ser negativo.");
        }

    }

    public void setDesarrollador(String desarrollador) {
        this.desarrollador = desarrollador;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {

        if (anioLanzamiento > 0) {
            this.anioLanzamiento = anioLanzamiento;
        } else {
            System.out.println("Error: el año de lanzamiento no puede ser negativo.");
        }
    }

    public void setJugable(boolean jugable) {
        this.jugable = jugable;
    }

}
