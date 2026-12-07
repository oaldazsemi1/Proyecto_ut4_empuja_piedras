package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.modelo.Personaje;

import java.sql.SQLOutput;
import java.util.Scanner;

public class GUI {

    Personaje personaje;

    public static void mostrarTitulo() {
        System.out.println();
        System.out.println("=========== PROYECTO UT4 ===========");
        System.out.println();
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles:");
        System.out.println("\tW. Mover arriba");
        System.out.println("\tA. Mover izquierda");
        System.out.println("\tS. Mover abajo");
        System.out.println("\tD. Mover derecha");
        System.out.println("\t0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        Scanner scanner = new Scanner(System.in);
        switch (scanner.nextLine()){
            case "J" -> System.out.print("{ " + Const.JUGADOR + " }");
            case "P" -> System.out.print("{ " + Const.PIEDRA + " }");
            case "D" -> System.out.print("{ " + Const.DESTINO + " }");
            case "." -> System.out.print("{ " + Const.LIBRE + " }");
            case "*" -> System.out.print("{ " + Const.COLOCADA + " }");
            case "+" -> System.out.print("{ " + Const.SUPERPUESTO + " }");
            default -> System.out.println("Opción no válida.");
        }

    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        Scanner scanner = new Scanner(System.in);
        mostrarMensaje("Realiza una acción");
        return scanner.nextLine();
    }
}
