/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmenoresterminado;

import java.util.Scanner;

public class Listas {

    Scanner leer = new Scanner(System.in);
    Nodo primero = new Nodo();
    Nodo ultimo = new Nodo();
    Nodo aux1 = new Nodo();
    Nodo aux2 = new Nodo();

    public Listas() {
        primero = null;
        ultimo = null;
        aux1 = null;
        aux2 = null;
    }
    //metodo para crear el primer nodo y preguntar si quiere seguir ingresando mas...

    public void insertarNodo() {
        String resp = null;

        do {
            Nodo nuevo = new Nodo(); // Validacion Nombre
            boolean nombreValido = false;
            while (!nombreValido) {
                System.out.println("Ingresa el nombre completo: ");
                String nombre = leer.nextLine();
                if (nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                    nuevo.nombreC = nombre;
                    nombreValido = true;
                } else {
                    System.out.println("El nombre solo debe contener letras, y espacios.");
                }
            }

            System.out.println("Ingresa la dirección: ");
            nuevo.direccion = leer.nextLine();

            boolean ciudadValido = false; // Validacion Ciudad
            while (!ciudadValido) {
                System.out.println("Ingresa la ciudad: ");
                String ciudads = leer.nextLine();
                if (ciudads.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                    nuevo.ciudad = ciudads;
                    ciudadValido = true;
                } else {
                    System.out.println("El nombre de la ciudad solo debe contener letras, y espacios.");
                }
            }

            boolean telefonoValido = false; // Validacion Telefono
            while (!telefonoValido) {
                System.out.println("Ingresa el teléfono: ");
                String telefono = leer.nextLine();
                if (telefono.matches("\\d{10}")) {
                    nuevo.telef = telefono;
                    telefonoValido = true;
                } else {
                    System.out.println("El teléfono debe ser un número válido de 10 dígitos.");
                }
            }

            boolean edadValida = false; // Validacion edad
            while (!edadValida) {

                System.out.println("Ingresa la edad: ");
                if (leer.hasNextInt()) {
                    int edades = leer.nextInt();
                    if (edades > 0) {
                        nuevo.edad = edades;
                        edadValida = true;
                    } else {
                        System.out.println("La edad debe ser un número positivo.");
                    }
                } else {
                    System.out.println("La edad debe ser un número válido.");
                    leer.next();
                }
            }

            leer.nextLine();

            System.out.println("\nNombre completo: " + nuevo.nombreC);
            System.out.println("Dirección: " + nuevo.direccion);
            System.out.println("Ciudad: " + nuevo.ciudad);
            System.out.println("Teléfono: " + nuevo.telef);
            System.out.println("Edad: " + nuevo.edad);
            // primer nodo
            if (primero == null) {
                primero = nuevo;
                primero.siguiente = null;
                ultimo = nuevo;
            } else {
                ultimo.siguiente = nuevo;
                nuevo.siguiente = null;
                ultimo = nuevo;
            }

            System.out.println("Nodo ingresado.");

            boolean respuestaValida = false; //Validacion si se quiere agregar un nodo o no
            while (!respuestaValida) {
                System.out.println("¿Desea hacer un nuevo nodo? (si/no)");
                resp = leer.nextLine();
                if (resp.equalsIgnoreCase("si") || resp.equalsIgnoreCase("no")) {
                    respuestaValida = true;
                } else {
                    System.out.println("Por favor, ingresa 'si' o 'no'.");
                }
            }
        } while (!resp.equalsIgnoreCase("no"));
    }

    //Metodo para insertar un nodo antes de otro nodo
    public void InsertarNodoAntes() {
        Nodo actual; //nuevo nodo llamado actual
        actual = primero; //que actual empiece a correr desde el primero
        boolean encontrado = false;
        System.out.println("ingrese el nombre completo a buscar: ");
        String nombreBuscado = leer.nextLine();
        Nodo r = new Nodo();//se crea un nodo r
        if (primero != null) {
            while (actual != null && encontrado != true) {
                if (actual.nombreC.equals(nombreBuscado)) {
                    System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                    encontrado = true;

                    Nodo nuevolist = new Nodo();//se crea el nuevo nodo de la lista
                    System.out.println("ingresa los datos del nuevo nodo");
                    //aqui se empieza a llenar el nuevo nodo con los 5 campos
                    boolean nombreValido = false;// Validacion Nombre
                    while (!nombreValido) {
                        System.out.println("Ingresa el nombre completo: ");
                        String nombre = leer.nextLine();
                        if (nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                            nuevolist.nombreC = nombre;
                            nombreValido = true;
                        } else {
                            System.out.println("El nombre solo debe contener letras, y espacios.");
                        }
                    }
                    System.out.println("ingresa la direccion: ");
                    nuevolist.direccion = leer.nextLine();
                    boolean ciudadValido = false; // Validacion Ciudad
                    while (!ciudadValido) {
                        System.out.println("Ingresa la ciudad: ");
                        String ciudads = leer.nextLine();
                        if (ciudads.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                            nuevolist.ciudad = ciudads;
                            ciudadValido = true;
                        } else {
                            System.out.println("El nombre de la ciudad solo debe contener letras, y espacios.");
                        }
                    }
                    boolean telefonoValido = false; // Validacion Telefono
                    while (!telefonoValido) {
                        System.out.println("Ingresa el teléfono: ");
                        String telefono = leer.nextLine();
                        if (telefono.matches("\\d{10}")) {
                            nuevolist.telef = telefono;
                            telefonoValido = true;
                        } else {
                            System.out.println("El teléfono debe ser un número válido de 10 dígitos.");
                        }
                    }

                    boolean edadValida = false;
                    while (!edadValida) { // Validacion edad
                        System.out.println("Ingresa la edad: ");
                        if (leer.hasNextInt()) {
                            int edades = leer.nextInt();
                            if (edades > 0) {
                                nuevolist.edad = edades;
                                edadValida = true;
                            } else {
                                System.out.println("La edad debe ser un número positivo.");
                            }
                        } else {
                            System.out.println("La edad debe ser un número válido.");
                            leer.next();
                        }
                    }
                    //se enlaza el nodo con el nodo siguiente
                    System.out.println("Nodo ingresado.");
                    nuevolist.siguiente = actual;

                    System.out.println("Nombre Completo: " + nuevolist.nombreC);
                    System.out.println("Dirección: " + nuevolist.direccion);
                    System.out.println("Ciudad: " + nuevolist.ciudad);
                    System.out.println("Teléfono " + nuevolist.telef);
                    System.out.println("Edad: " + nuevolist.edad);
                    System.out.println();

                    //por si solo hay un nodo de la lista, y esa es la que se busca
                    if (actual == primero) {//si el nodo actual en su campo siguiente es igual a null haz
                        primero = nuevolist;
                        //enlace del nodo con el dato anterior
                    } else {
                        r.siguiente = nuevolist;
                    }
                    //negativo del buscar dato
                } else {
                    r = actual;
                    actual = actual.siguiente;
                }
            }
            if (!encontrado) {
                System.out.println("\nNombre no encontrado de la lista.\n");
            }
        } else {
            System.out.println("la lista esta vacia.");
        }
    }

    //metodo para insertar un nodo despues de otro nodo
    public void InsertarNodoDespues() {
        Nodo actual; //nuevo nodo llamado actual
        actual = primero; //que actual empiece a correr desde el primero
        boolean encontrado = false;
        System.out.println("ingrese el nombre completo a buscar: ");
        String nombreBuscado = leer.nextLine();

        if (primero != null) {
            while (actual != null && encontrado != true) {

                if (actual.nombreC.equals(nombreBuscado)) {
                    System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                    encontrado = true;

                    Nodo nuevolist = new Nodo();//se crea el nuevo nodo de la lista

                    System.out.println("ingresa los datos del nuevo nodo");
                    //aqui se empieza a llenar el nuevo nodo con los 5 campos

                    boolean nombreValido = false; // Validacion Nombre
                    while (!nombreValido) {
                        System.out.println("Ingresa el nombre: ");
                        String nombre = leer.nextLine();
                        if (nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                            nuevolist.nombreC = nombre;
                            nombreValido = true;
                        } else {
                            System.out.println("El nombre solo debe contener letras, y espacios.");
                        }
                    }

                    System.out.println("ingresa la direccion: ");
                    nuevolist.direccion = leer.nextLine();

                    boolean ciudadValido = false; // Validacion Ciudad
                    while (!ciudadValido) {
                        System.out.println("Ingresa la ciudad: ");
                        String ciudads = leer.nextLine();
                        if (ciudads.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                            nuevolist.ciudad = ciudads;
                            ciudadValido = true;
                        } else {
                            System.out.println("El nombre de la ciudad solo debe contener letras, y espacios.");
                        }
                    }

                    boolean telefonoValido = false; // Validacion Telefono
                    while (!telefonoValido) {
                        System.out.println("Ingresa el teléfono: ");
                        String telefono = leer.nextLine();
                        if (telefono.matches("\\d{10}")) {
                            nuevolist.telef = telefono;
                            telefonoValido = true;
                        } else {
                            System.out.println("El teléfono debe ser un número válido de 10 dígitos.");
                        }
                    }

                    boolean edadValida = false;
                    while (!edadValida) {

                        System.out.println("Ingresa la edad: ");
                        if (leer.hasNextInt()) {
                            int edades = leer.nextInt();
                            if (edades > 0) {
                                nuevolist.edad = edades;
                                edadValida = true;
                            } else {
                                System.out.println("La edad debe ser un número positivo.");
                            }
                        } else {
                            System.out.println("La edad debe ser un número válido.");
                            leer.next();
                        }
                    }
                    //enlace de el nodo
                    System.out.println("Nodo ingresado.");
                    nuevolist.siguiente = actual.siguiente;
                    actual.siguiente = nuevolist;

                    System.out.println("Nombre Completo: " + nuevolist.nombreC);
                    System.out.println("Dirección: " + nuevolist.direccion);
                    System.out.println("Ciudad:  " + nuevolist.ciudad);
                    System.out.println("Teléfono: " + nuevolist.telef);
                    System.out.println("Edad: " + nuevolist.edad);
                    System.out.println();

                } else {
                    //hace el recorrido de nodos
                    actual = actual.siguiente;
                }

            }
            // cuadno no se encuentra el nodo
            if (!encontrado) {
                System.out.println("\nNombre no encontrado de la lista.\n");
            }
        } else {
            System.out.println("la lista esta vacia.");
        }
    }

    public void EliminarNodoAntes() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (primero.siguiente == null) {
            System.out.println("No existen datos antes del primer nodo IMPOSIBLE REALIZAR LA ACCIÓN");
            return;
        }

        Nodo actual = primero; // Actual starts from the first node
        boolean encontrado = false;
        System.out.println("Ingrese el nombre completo a buscar: ");
        String nombreBuscado = leer.nextLine();

        while (actual != null && !encontrado) {
            if (actual.nombreC.equals(nombreBuscado)) {
                System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                encontrado = true;

                if (actual == primero) {
                    System.out.println("Este es el primer nodo, por lo tanto no se puede eliminar un nodo");
                } else if (aux2 == primero) {
                    // Si solo hay dos nodos y quieres eliminar el primero
                    primero = actual;
                    aux2 = null; //se elimina el nodo primero de la lista
                    System.out.println("Nodo con el nombre eliminado antes de la lista.");
                } else {
                    //elimina el nodo antes del buscado
                    if (aux2 != null) {
                        aux1.siguiente = actual;
                        aux2 = null;
                        System.out.println("Nodo eliminado antes de la lista.");
                    }
                }
                //parte negativa de buscar recorre nodos
            } else {
                aux1 = aux2;
                aux2 = actual;
                actual = actual.siguiente;
            }
        }

        if (!encontrado) {
            System.out.println("\nNombre no encontrado de la lista.\n");
        }
    }

    //metodo para eliminar un nodo despues de un dato buscado
    public void EliminarNodoDespues() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (primero.siguiente == null) {
            System.out.println("No existe dato que eliminar después del primer nodo IMPOSIBLE REALIZAR LA ACCIÓN");
            return;
        }

        Nodo actual = primero;
        boolean encontrado = false;
        System.out.println("Ingrese el nombre completo a buscar: ");
        String nombreBuscado = leer.nextLine();

        while (actual != null && !encontrado) {
            if (actual.nombreC.equals(nombreBuscado)) {
                System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                encontrado = true;

                if (actual.siguiente == null) {
                    System.out.println("No hay nodos por delante que eliminar");
                } else {
                    Nodo r = actual.siguiente;
                    actual.siguiente = r.siguiente;
                    r = null;
                    System.out.println("Nodo eliminado despues de la lista.");
                }
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nNombre no encontrado en la lista.\n");
        }
    }

    //metodo para editar un nodo con respecto a la busqueda del nombre de la persona
    public void buscarYEditarNodo() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.println("Ingrese el nombre completo a buscar: ");
        String nombreBuscado = leer.nextLine();

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.nombreC.equals(nombreBuscado)) {
                System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                encontrado = true;
                System.out.println("---------------------------------------------------------------------------------");
                System.out.println("DATOS DEL NODO INGRESADO ANTERIOMENTE");

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);

                String resp = " ";
                do {
                    System.out.println("----------------------------------------------------------------------------------");
                    System.out.println("¿Qué campo desea modificar?");
                    System.out.println("1. Nombre");
                    System.out.println("2. Dirección");
                    System.out.println("3. Ciudad");
                    System.out.println("4. Teléfono");
                    System.out.println("5. Edad");

                    boolean entradaValida = false;
                    int opcion = 0;

                    while (!entradaValida) {
                        try {
                            opcion = leer.nextInt();
                            leer.nextLine();
                            if (opcion < 1 || opcion > 5) {
                                System.out.println("Error: Debes ingresar un número válido entre 1 y 5.");
                            } else {
                                entradaValida = true;
                            }
                        } catch (Exception e) {
                            System.out.println("Error: Debes ingresar un número válido.");
                            leer.nextLine();
                        }
                    }

                    switch (opcion) {
                        case 1:
                            boolean nombreValido = false;
                            while (!nombreValido) {
                                System.out.println("Ingrese el nuevo nombre: ");
                                String nuevoNombre = leer.nextLine();
                                if (!nuevoNombre.isEmpty() && nuevoNombre.matches("[a-zA-Z ]+")) {
                                    actual.nombreC = nuevoNombre;
                                    nombreValido = true;
                                } else {
                                    System.out.println("El nombre no puede estar vacío y solo debe contener letras.");
                                }
                            }
                            break;

                        case 2:
                            boolean direccionValida = false;
                            while (!direccionValida) {
                                System.out.println("Ingrese la nueva dirección: ");
                                String nuevaDireccion = leer.nextLine();
                                if (!nuevaDireccion.isEmpty()) {
                                    actual.direccion = nuevaDireccion;
                                    direccionValida = true;
                                } else {
                                    System.out.println("La dirección no puede estar vacía.");
                                }
                            }
                            break;
                        case 3:
                            boolean cuidadValida = false;
                            while (!cuidadValida) {
                                System.out.println("Ingrese la nueva ciudad: ");
                                String nuevaCiudad = leer.nextLine();
                                if (!nuevaCiudad.isEmpty() && nuevaCiudad.matches("[a-zA-Z ]+")) {
                                    actual.ciudad = nuevaCiudad;
                                    cuidadValida = true;
                                } else {
                                    System.out.println("La ciudad no puede estar vacía y debe contener solo letras.");
                                }
                            }
                            break;
                        case 4:
                            boolean teleValido = false;
                            while (!teleValido) {
                                System.out.println("Ingrese el nuevo teléfono: ");
                                String nuevoTelefono = leer.nextLine();
                                if (!nuevoTelefono.isEmpty() && nuevoTelefono.matches("\\d{10}")) {
                                    actual.telef = nuevoTelefono;
                                    teleValido = true;
                                } else {
                                    System.out.println("El teléfono debe ser un número válido de 10 dígitos y no puede estar vacío.");
                                }
                            }
                            break;
                        case 5:
                            boolean edadValida = false;
                            while (!edadValida) {
                                System.out.println("Ingrese la nueva edad: ");
                                try {
                                    int nuevaEdad = leer.nextInt();
                                    if (nuevaEdad > 0) {
                                        actual.edad = nuevaEdad;
                                        leer.nextLine();
                                        edadValida = true;
                                    } else {
                                        System.out.println("La edad debe ser un número positivo.");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Error: Debes ingresar un número válido.");
                                    leer.nextLine();
                                }
                            }
                            break;

                        default:
                            System.out.println("Opción no válida.");
                    }

                    System.out.println("\nNodo editado con éxito.");

                    boolean respuestaValida = false;
                    while (!respuestaValida) {
                        System.out.println("Desea cambiarle algo mas a este nodo? ");
                        resp = leer.nextLine();
                        if (resp.equalsIgnoreCase("si") || resp.equalsIgnoreCase("no")) {
                            respuestaValida = true;
                        } else {
                            System.out.println("Por favor, ingresa 'si' o 'no'.");
                        }
                    }

                } while (!resp.equalsIgnoreCase("no"));
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nNombre no encontrado en la lista.\n");
        }
    }

    public void buscarPorDato() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        String continuar;
        do {
            System.out.println("¿Por qué dato deseas buscar?");
            System.out.println("1. Nombre");
            System.out.println("2. Dirección");
            System.out.println("3. Ciudad");
            System.out.println("4. Telefono");
            System.out.println("5. Edad");

            int opcion = 0;
            boolean entradaValida = false;

            while (!entradaValida) {
                try {
                    opcion = leer.nextInt();
                    leer.nextLine();
                    if (opcion < 1 || opcion > 5) {
                        System.out.println("Error: Debes ingresar un número válido entre 1 y 5.");
                    } else {
                        entradaValida = true;
                    }
                } catch (Exception e) {
                    System.out.println("Error: Debes ingresar un número válido.");
                    leer.nextLine();
                }
            }

            switch (opcion) {
                case 1:
                    buscarPorNombre();
                    break;
                case 2:
                    buscarPorDireccion();
                    break;
                case 3:
                    buscarPorCiudad();
                    break;
                case 4:
                    buscarPorTelefono();
                    break;
                case 5:
                    buscarPorEdad();
                    continuar = leer.nextLine();
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            System.out.println("¿Deseas realizar otra busqueda? (si/no)");
            continuar = leer.nextLine();
        } while (continuar.equalsIgnoreCase("si"));
    }

    public void buscarPorNombre() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        String nombreBuscado = "";
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.println("Ingrese el nombre a buscar: ");
            nombreBuscado = leer.nextLine();
            if (!nombreBuscado.matches("[a-zA-Z ]+")) {
                System.out.println("Error: Debes ingresar solo letras y espacios.");
            } else {
                entradaValida = true;
            }
        }

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.nombreC.equals(nombreBuscado)) {
                System.out.println("\nNodo con el nombre " + actual.nombreC + " encontrado\n");
                encontrado = true;

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nNombre no encontrado en la lista.\n");
        }
    }

    public void buscarPorDireccion() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        String direccionBuscado = "";
        boolean entradaValida = false;

        while (!entradaValida) {

            System.out.println("Ingrese la direccion a buscar: ");
            direccionBuscado = leer.nextLine();
            entradaValida = true;

        }

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.direccion.equals(direccionBuscado)) {
                System.out.println("\nNodo con la direccion " + actual.direccion + " encontrado\n");
                encontrado = true;

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nDireccion no encontrada en la lista.\n");
        }
    }

    public void buscarPorCiudad() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        String ciudadBuscado = "";
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.println("Ingrese la ciudad a buscar: ");
            ciudadBuscado = leer.nextLine();
            if (!ciudadBuscado.matches("[a-zA-Z ]+")) {
                System.out.println("Entrada inválida. Por favor, ingrese solo letras y espacios.");
            } else {
                entradaValida = true;
            }
        }

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.ciudad.equals(ciudadBuscado)) {
                System.out.println("\nNodo con la ciudad " + actual.ciudad + " encontrado\n");
                encontrado = true;

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nCiudad no encontrada en la lista.\n");
        }
    }

    public void buscarPorTelefono() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        String telefonoBuscado = "";
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.println("Ingrese el teléfono a buscar: ");
            telefonoBuscado = leer.nextLine();
            if (!telefonoBuscado.matches("\\d{10}")) {
                System.out.println("Error: Debes ingresar un número válido de exactamente 10 dígitos.");
            } else {
                entradaValida = true;
            }
        }

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.telef.equals(telefonoBuscado)) {
                System.out.println("\nNodo con el teléfono " + actual.telef + " encontrado\n");
                encontrado = true;

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nTeléfono no encontrado en la lista.\n");
        }
    }

    public void buscarPorEdad() {
        if (primero == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        int edadBuscado = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                System.out.println("Ingrese la edad a buscar: ");
                edadBuscado = leer.nextInt();
                if (edadBuscado < 10 || edadBuscado > 80) {
                    System.out.println("Error: Debes ingresar una edad válida entre 10 y 80 años.");
                } else {
                    entradaValida = true;
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar una edad válida.");
                leer.nextLine();
            }
        }

        Nodo actual = primero;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.edad == edadBuscado) {
                System.out.println("\nNodo con la edad " + actual.edad + " encontrado\n");
                encontrado = true;

                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\nEdad no encontrada en la lista.\n");
        }
    }

//metodo de menores
    public void MostrarMenore() {
        int menores = 0;
        System.out.println("\nPersonas menores a 18 años:");
        for (Nodo actual = primero; actual != null; actual = actual.siguiente) {
            if (actual.edad < 18) {
                System.out.println("Nombre completo: " + actual.nombreC);
                System.out.println("Dirección: " + actual.direccion);
                System.out.println("Ciudad: " + actual.ciudad);
                System.out.println("Teléfono: " + actual.telef);
                System.out.println("Edad: " + actual.edad);
                System.out.println();
                menores++;

            }

        }
        System.out.println("Cantidad de menores de 18 años: " + menores);

        if (menores >= 5 && menores <= 8) {
            System.out.println("<El establecimiento debe sellarse y/o cerrarse…>");
        } else {
            System.out.println("<Sin novedad alguna>…\n");
        }

    }
    //metodo para correr la lista

    public void CorrerLista() {
        Nodo actual = new Nodo(); //nuevo nodo llamado actual
        actual = primero; //que actual empiece a correr desde el primero
        int conta = 0;
        if (primero != null) {
            while (actual != null) {
                System.out.println("----------------------------");
                System.out.println("Nombre completo: " + actual.nombreC);//+" "+conta+1);
                System.out.println("Direccion: " + actual.direccion);
                System.out.println("Cuidad:  " + actual.ciudad);
                System.out.println("Telefono:  " + actual.telef);
                System.out.println("Edad:  " + actual.edad);
                actual = actual.siguiente;
                conta++;
                System.out.println("-----------------------------");
                System.out.println();
            }
        } else {
            System.out.println("la lista esta vacia.");
        }
        System.out.println("\nTotal de nodos: " + conta);
    }
}
