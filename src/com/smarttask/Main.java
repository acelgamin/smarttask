package com.smarttask;

import java.util.Scanner;

/**
 * represeta una tarea dentro del smarttask.
 * esta clase sirve como base para diferentes tareas
 * 
 * benjamin suarez
 */
public class Main {
    public static void main(String[] args) {

        GestorTareas gestor = new GestorTareas();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n=== SMARTTASK ===");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Marcar como completada");
            System.out.println("4. Eliminar tarea");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Prioridad (1=Normal, 2=Urgente): ");
                    int prioridad = sc.nextInt();

                    gestor.agregarTarea(nombre, prioridad);
                    break;

                case 2:
                    gestor.listarTareas();
                    break;

                case 3:
                    System.out.print("ID tarea: ");
                    int idC = sc.nextInt();
                    gestor.marcarComoCompletada(idC);
                    break;

                case 4:
                    System.out.print("ID tarea: ");
                    int idE = sc.nextInt();
                    gestor.eliminarTarea(idE);
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}