import recursos.Docente;
import recursos.Administrativo;
import recursos.gestionEmpleados;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //docente
        Scanner sc = new Scanner(System.in);
        gestionEmpleados gestion = new gestionEmpleados();
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE GESTIÓN ---");
            System.out.println("1. Agregar Docente");
            System.out.println("2. Agregar Administrativo");
            System.out.println("3. Filtrar Docentes por Programa");
            System.out.println("4. Mostrar todos los Administrativos");
            System.out.println("5. Buscar por Cédula");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: "); String nD = sc.nextLine();
                    System.out.print("Apellido: "); String aD = sc.nextLine();
                    System.out.print("Edad: "); int eD = sc.nextInt();
                    System.out.print("Cédula: "); int cD = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Código: "); String codD = sc.nextLine();
                    System.out.print("Programa: "); String proD = sc.nextLine();

                    gestion.agregarDocente(new Docente(nD, aD, eD, cD, codD, proD));
                    System.out.println("¡Docente agregado!");
                    break;

                case 2:
                    System.out.print("Nombre: "); String nA = sc.nextLine();
                    System.out.print("Apellido: "); String aA = sc.nextLine();
                    System.out.print("Edad: "); int eA = sc.nextInt();
                    System.out.print("Cédula: "); int cA = sc.nextInt();

                    gestion.agregarAdmistrativo(new Administrativo(nA, aA, eA, cA));
                    System.out.println("¡Administrativo agregado!");
                    break;

                case 3:
                    System.out.print("Ingrese el programa a buscar: ");
                    String progBusqueda = sc.nextLine();
                    List<String> docentes = gestion.filtrarPrograma(progBusqueda);
                    System.out.println("Resultados: " + docentes);
                    break;

                case 4:
                    List<String> adminis = gestion.filtrarAdministrativos();
                    System.out.println("Lista alfabetica de los Administrativos por apellido: " + adminis);
                    break;

                case 5:
                    System.out.print("Ingrese cédula a buscar: ");
                    int cedBusca = sc.nextInt();
                    gestion.filtrarPorCedula(cedBusca);
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}