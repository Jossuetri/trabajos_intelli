package platzi.play;

import platzi.play.contenido.pelicula;
import platzi.play.plataforma.Usuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
          pelicula p1 = new pelicula();
          p1.titulo = "paw patrol";
          p1.anioEstreno= 2019;
          p1.genero = "infantil";
          p1.calificar(4.4);

        Usuario user1 = new Usuario();
        user1.nombre = "jose";
        user1.apellido = "alcides";
        user1.edad= 18;
        user1.ver(p1);
//          System.out.println(p1.obtenerFichaTencina());
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("cual es tu nombre? ");
//
//        String nombre = scanner.nextLine();
//
//        System.out.println( nombre + " cuantos años tienes?");
//        int edad = Integer.parseInt(scanner.nextLine());
    }
}