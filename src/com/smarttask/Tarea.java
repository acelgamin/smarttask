package com.smarttask;

public class Tarea {
    /**
     * aca va el comportamiento de los objetos
     * los constructores, getters, setters y metodos para mostrar la info de la
     * tarea.
     * 
     * 
     */

    private int id;
    private String nombre;
    private boolean completada;

    public Tarea(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.completada = false;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void marcarCompletada() {
        this.completada = true;
    }

    public String mostrarInfo() {
        return id + " - " + nombre + " - " + (completada ? "✔" : "✘");
    }
}