package org.example;

import java.io.BufferedWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    private static ArrayList<Doctor> doctores = new ArrayList<>();
    private static ArrayList<Paciente> pacientes = new ArrayList<>();
    private static ArrayList<Cita> citas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static boolean primeraVez = false;

    static void main() {
        if (!primeraVez) {
            System.out.println("Enter para continuar");
        }
        primeraVez = true;
        sc.nextLine();
        String nombre = "";
        String contrasena = "";
        System.out.println("Por favor, introduzca su nombre de usuario y contraseña.");
        while (!nombre.equals("Admin") && !contrasena.equals("Password")) {
        System.out.print("Nombre: ");
        nombre = sc.nextLine();
        System.out.print("Contraseña: ");
        contrasena = sc.nextLine();
        if (!nombre.equals("Admin") && !contrasena.equals("Password")) {
            System.out.println("Por favor, introduzca un nombre de usuario y una contraseña correctos.");
        }
        }

        int opcion = 0;
        System.out.println("¡Bienvenidos a la versión 1.0 de la app del hospital!");
        System.out.println("Por favor, seleccione una opción");
        while (opcion != 1 && opcion != 2 && opcion != 3) {
            System.out.println("1. Registrar Doctor");
            System.out.println("2. Registrar Paciente");
            System.out.println("3. Crear Cita");
            System.out.print("Opcion: ");
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                if (opcion != 1 && opcion != 2 && opcion != 3) {
                    System.out.println("Por favor, seleccione la opción correcta.");
                }
            } else {
                System.out.println("Opcion incorrecta");
                sc.next();
            }
        }
        switch(opcion) {
            case 1:
                crearDoctor();
                break;
            case 2:
                crearPaciente();
                break;
            case 3:
                crearCita();
                break;
            default:
                System.out.println("Opcion incorrecta");
        }

    }

    private static void crearDoctor() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor, ingrese la información del Doctor.");
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();
        Doctor doctor = new Doctor(id, nombre, especialidad);
        doctores.add(doctor);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Doctores.txt"));
            writer.write(id + "," + nombre + "," + especialidad + System.lineSeparator());
            writer.close();
            System.out.println("Se escribió correctamente en el archivo Doctores.txt");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        main();
    }

    private static void crearPaciente() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor, ingrese la información del Paciente.");
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        Paciente paciente = new Paciente(id, nombre);
        pacientes.add(paciente);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Pacientes.txt"));
            writer.write(id + "," + nombre + System.lineSeparator());
            writer.close();
            System.out.println("Se escribió correctamente en el archivo Pacientes.txt");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        main();
    }

    private static void crearCita() {
        Scanner sc = new Scanner(System.in);

        String horario = "";

        System.out.println("Por favor, ingrese la información de la Cita.");
        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.println("Formato: yyyy-MM-dd HH:mm (ej: 1986-04-08 12:30)");

        LocalDateTime dateTime = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        while (dateTime == null) {
            System.out.print("Hora de la Cita: ");
            horario = sc.nextLine();

            try {
                dateTime = LocalDateTime.parse(horario, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato incorrecto. Intenta de nuevo.");
            }
        }

        String doctorId = "";
        while(!verificarDoctor(doctorId)) {
            System.out.print("Doctor ID: ");
            doctorId = sc.nextLine();
            System.out.println("Por favor, introduzca un número de identificación de doctor válido.");
        }

        String pacienteId = "";
        while(!verificarPaciente(pacienteId)) {
            System.out.print("Paciente ID: " );
            pacienteId = sc.nextLine();
            System.out.println("Por favor, introduzca un número de identificación de paciente válido.");
        }
        Cita cita = new Cita(id, dateTime, doctorId, pacienteId );
        citas.add(cita);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Citas.txt"));
            writer.write(id + "," + horario + "," + doctorId + "," + pacienteId + System.lineSeparator());
            writer.close();
            System.out.println("Se escribió correctamente en el archivo Citas.txt");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        main();
    }

    private static boolean verificarPaciente(String pacienteId) {
        for (Paciente paciente : pacientes) {
            if(pacienteId.equals(paciente.getId())) {
                return true;
            }
        }
        return false;
    }
    private static boolean verificarDoctor(String doctorId) {
        for (Doctor doctor : doctores) {
            if(doctorId.equals(doctor.getId())) {
                return true;
            }
        }
        return false;
    }
}
