/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmenoresterminado;

import java.util.Scanner;

/**
 *
 * @author josei
 */
public class ControlMenoresTerminado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int opcion;
        Listas lis = new Listas();
        boolean ingreso = false;

        do {
            System.out.println("[1]. Ingresar personas");
            System.out.println("[2]. Salir.");
            System.out.println("Digite una opcion: ");
            while (!leer.hasNextInt()) {
                System.out.println("Por favor, ingresa un número entero de las opciones que se dan.");
                leer.next();
            }

            opcion = leer.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Haz tu lista\n");
                    lis.insertarNodo();
                    ingreso=true;
                    break;
                case 2:
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("\nDigite un valor correcto.");
                    break;
            }
        } while (!ingreso&&opcion!=2);

        do {
            System.out.println("-----------------MENU------------------");
            System.out.println("[1].ingresar una persona antes de otra");
            System.out.println("[2].ingresar una persona despues de otra");
            System.out.println("[3].eliminar una persona antes de otra");
            System.out.println("[4].eliminar una persona despues de otra");
            System.out.println("[5].modificar campos");
            System.out.println("[6].buscar por campo especifico");
            System.out.println("[7].consultar la lista");
            System.out.println("[8].mostrar menores de edad y verificar establecimiento");
            System.out.println("[9].salir");
            System.out.println("---------------------------------------");
            System.out.println("Elige una opcion: ");

            while (!leer.hasNextInt()) {
                System.out.println("Por favor, ingresa un número entero de las opciones que se dan.");
                leer.next();
            }
            opcion = leer.nextInt();

            switch (opcion) {
                /*
                case 1:
                    System.out.println("Haz tu lista.\n");
                    lis.insertarNodo();
                    break;
                */
                
                case 1:
                    System.out.println("Inserta un nodo antes de otro nodo.");
                    lis.InsertarNodoAntes();
                    break;
                case 2:
                    System.out.println("Inserta un nodo despues de otro nodo.");
                    lis.InsertarNodoDespues();
                    break;
                case 3:
                    System.out.println("Eliminar un nodo antes de otro nodo");
                    lis.EliminarNodoAntes();
                    break;
                case 4:
                    System.out.println("Eliminar un nodo despues de otro nodo");
                    lis.EliminarNodoDespues();
                    break;
                case 5:
                    System.out.println("cambia un nodo de la lista.");
                    lis.buscarYEditarNodo();
                    break;
                case 6:
                    System.out.println("Busca un campo en especifico en un nodo.");
                    lis.buscarPorDato();
                    break;
                case 7:
                    System.out.println("Consulta de tu lista completa");
                    lis.CorrerLista();
                    break;
                case 8:
                    lis.MostrarMenore();
                    break;
                case 9:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Digite un valor correcto.");
                    System.out.println();
                    break;
            }
        } while (opcion != 9);
    }

}
