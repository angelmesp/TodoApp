package com.galileo.todoapp;

public class Tarea {

    private int id;
    private String nombre;
    private String descripcion;
    private String tipo;
    private boolean completada;

    public Tarea(int id, String nombre, String descripcion, String tipo, boolean completada) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.completada = completada;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}
