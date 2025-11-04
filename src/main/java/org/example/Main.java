package org.example;

import org.example.Conexiones.ConexionFinal;
import org.example.Conexiones.ConexionInicio;
import org.example.Gestores.GestorBBDD;
import org.example.Gestores.GestorMigracion;

import java.sql.Connection;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner es = new Scanner(System.in);

        Connection conInicio = ConexionInicio.getConexion();
        Connection conFinal = ConexionFinal.getConexion();
        GestorMigracion gm = new GestorMigracion();
        GestorBBDD gestor = new GestorBBDD(conInicio);

        int opcion = 0;
        do {
            System.out.println("\n| M   E   N   U |");
            System.out.println("---------------------");
            System.out.println("[1️⃣] | Crear las tablas");
            System.out.println("[2️⃣] | Pasar los datos");
            System.out.println("[3️⃣] | Insertar un juego");
            System.out.println("[4️⃣] | Modificar un juego");
            System.out.println("[5️⃣] | Mostrar los juegos por compañía");
            System.out.println("[0️⃣] | Salir");
            System.out.print("[➡️] Escribe aqui: ");
            opcion = es.nextInt();

            switch (opcion) {
                case 1:
                    gm.crearTablas(conInicio, conFinal);
                    break;

                case 2:
                    gm.pasarDatos(conInicio, conFinal);
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = es.nextInt();
                    es.nextLine();
                    System.out.print("Título: ");
                    String title = es.nextLine();
                    System.out.print("Desarrollador: ");
                    String dev = es.nextLine();
                    System.out.print("Publisher: ");
                    String pub = es.nextLine();
                    System.out.print("Europe PAL: ");
                    String eu = es.nextLine();
                    System.out.print("Japan: ");
                    String jp = es.nextLine();
                    System.out.print("North America: ");
                    String na = es.nextLine();

                    gestor.insertarJuego(new Juego(id, title, dev, pub, eu, jp, na));
                    break;

                case 4:
                    System.out.print("ID del juego a modificar: ");
                    int id_juego = es.nextInt();
                    es.nextLine();
                    System.out.print("Nuevo título: ");
                    String nuevoTitulo = es.nextLine();
                    System.out.print("Nuevo developer: ");
                    String nuevoDev = es.nextLine();
                    System.out.print("Nuevo publisher: ");
                    String nuevoPub = es.nextLine();
                    System.out.print("Nuevo Europe PAL: ");
                    String nuevoEu = es.nextLine();
                    System.out.print("Nuevo Japan: ");
                    String nuevoJp = es.nextLine();
                    System.out.print("Nuevo North America: ");
                    String nuevoNa = es.nextLine();

                    gestor.modificarJuego(new Juego(id_juego, nuevoTitulo, nuevoDev, nuevoPub, nuevoEu, nuevoJp, nuevoNa));
                    break;

                case 5:
                    gestor.juegosPorCompania();
                    break;

                case 0:
                    System.out.println("\n[👌] NOS FUIMO!");
                    break;

                default:
                    System.out.println("\n[❌] OPCIÓN INCORRECTA");
                    break;
            }
        } while (opcion != 0);

        es.close();
    }
}