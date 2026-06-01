package com.agenda;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {

    // Atributo HashMap
    private HashMap<String, String> contactos;

    // Ruta del archivo CSV donde se almacenan los contactos
    private static final String ARCHIVO = "contactos.csv";

    // BufferedReader compartido para leer entrada del usuario
    private BufferedReader br;

    public AddressBook() {
        contactos = new HashMap<>();
        br = new BufferedReader(new InputStreamReader(System.in));
        load();
    }

    public void load() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                    String[] partes = linea.split(",", 2);
                    if (partes.length == 2) {
                        contactos.put(partes[0].trim(), partes[1].trim());
                    }
                }
            }
            System.out.println("Contactos cargados correctamente.");
        } catch (IOException e) {
            System.out.println("Archivo no encontrado. Se iniciará con una agenda vacía.");
        }
    }

    public void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Map.Entry<String, String> entrada : contactos.entrySet()) {
                writer.write(entrada.getKey() + "," + entrada.getValue());
                writer.newLine();
            }
            System.out.println("Contactos guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    public void list() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        System.out.println("\nContactos:");
        for (Map.Entry<String, String> entrada : contactos.entrySet()) {
            System.out.println(entrada.getKey() + " : " + entrada.getValue());
        }
    }

    public void create() {
        try {
            System.out.print("\nIngresa el número telefónico: ");
            String numero = br.readLine().trim();

            if (!numero.matches("\\d{10,}")) {
                System.out.println("Número inválido. Debe contener al menos 10 dígitos.");
                return;
            }

            if (contactos.containsKey(numero)) {
                System.out.println("Ya existe un contacto con ese número: "
                        + contactos.get(numero));
                return;
            }

            System.out.print("Ingresa el nombre del contacto: ");
            String nombre = br.readLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
                return;
            }

            contactos.put(numero, nombre);
            save();
            System.out.println("Contacto '" + nombre + "' guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al leer la entrada: " + e.getMessage());
        }
    }

    public void delete() {
        try {
            System.out.print("\nIngresa el número telefónico a eliminar: ");
            String numero = br.readLine().trim();

            if (!contactos.containsKey(numero)) {
                System.out.println("No se encontró ningún contacto con el número: " + numero);
                return;
            }

            String nombre = contactos.get(numero);
            System.out.print("¿Confirmas eliminar a '" + nombre + "'? (s/n): ");
            String confirmacion = br.readLine().trim().toLowerCase();

            if (confirmacion.equals("s")) {
                contactos.remove(numero);
                save();
                System.out.println("Contacto '" + nombre + "' eliminado correctamente.");
            } else {
                System.out.println("Operación cancelada.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer la entrada: " + e.getMessage());
        }
    }

    public void search() {
        try {
            System.out.print("\nIngresa el número a buscar: ");
            String numero = br.readLine().trim();

            if (contactos.containsKey(numero)) {
                System.out.println("Contacto encontrado: "
                        + numero + " : " + contactos.get(numero));
            } else {
                System.out.println("No se encontró ningún contacto con ese número.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer la entrada: " + e.getMessage());
        }
    }

    public void menu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n╔══════════════════════════╗");
            System.out.println("║     AGENDA TELEFÓNICA    ║");
            System.out.println("╠══════════════════════════╣");
            System.out.println("║  1. Listar contactos     ║");
            System.out.println("║  2. Crear contacto       ║");
            System.out.println("║  3. Eliminar contacto    ║");
            System.out.println("║  4. Buscar contacto      ║");
            System.out.println("║  0. Salir                ║");
            System.out.println("╚══════════════════════════╝");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(br.readLine().trim());

                switch (opcion) {
                    case 1 -> list();
                    case 2 -> create();
                    case 3 -> delete();
                    case 4 -> search();
                    case 0 -> System.out.println("¡Hasta pronto!");
                    default -> System.out.println("Opción inválida. Intenta de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Por favor ingresa un número válido.");
            } catch (IOException e) {
                System.out.println("Error al leer la entrada: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        AddressBook agenda = new AddressBook();
        agenda.menu();
    }
}