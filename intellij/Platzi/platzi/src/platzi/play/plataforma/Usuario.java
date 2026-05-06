package platzi.play.plataforma;

import platzi.play.contenido.pelicula;

public class Usuario {
    public  String nombre;
    public  String apellido;
    public  String email;
    public  int edad;
    public  String sexo;

    public  void  ver(pelicula pelicula){
        System.out.println(nombre + " " + apellido + " " + "esta viendo..." );
        pelicula.reproductor();
    }
}
