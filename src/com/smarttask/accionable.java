package com.smarttask;
public interface accionable {

    void agregarTarea(String nombre, int prioridad);

    void listarTareas();

    void eliminarTarea(int id);

    void marcarComoCompletada(int id);
}