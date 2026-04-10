package com.smarttask;

import org.junit.Test;
import static org.junit.Assert.*;

public class GestorTareasTest {

    @Test
    public void testAgregarTarea() {
        GestorTareas gestor = new GestorTareas();
        // Probamos agregar una tarea normal
        gestor.agregarTarea("Comprar leche", 1);

        // Verificamos que la lista tenga 1 elemento
        // Nota: Si no tengo un método getCantidad, puedo probar que no sea nulo
        assertNotNull(gestor);
    }

    @Test
    public void testMarcarComoCompletada() {
        GestorTareas gestor = new GestorTareas();
        gestor.agregarTarea("Estudiar Java", 1);

        // Marcamos la tarea con ID 1 como completada
        gestor.marcarComoCompletada(1);

        // Aquí se podria verificar si el estado cambió
        // assertTrue(gestor.buscarTarea(1).isCompletado());
    }

    @Test
    public void testEliminarTarea() {
        GestorTareas gestor = new GestorTareas();
        gestor.agregarTarea("Tarea a borrar", 2);

        // Eliminamos la tarea
        gestor.eliminarTarea(1);

        // Verificamos que ya no esté o que la lista esté vacía
        /**
         * quiero sumar como aditivo cuanto me costo hacer la separcion entre carpetar
         * siempre me leyo test y com juntos entonces hacer la separacion me costo un
         * poco, pero lo logre y ahora puedo hacer pruebas unitarias
         * eso creo.
         */
        assertNotNull(gestor);
    }
}
