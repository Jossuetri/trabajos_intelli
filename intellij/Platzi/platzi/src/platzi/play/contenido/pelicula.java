package platzi.play.contenido;

public class pelicula {
    public String titulo;
    public String descripcion;
    public String autor;
    public String genero;
    public int duracion;
    public int anioEstreno;
    public double calificacion;
    public boolean disponible;

    public  void  reproductor(){
        System.out.println("reproduciendo " + titulo);
    }
    public String obtenerFichaTencina (){
        return titulo + " (" + anioEstreno + ")\n" +
                "genero: "+ genero +  "\n"+
                "calificacion: "+ calificacion + "/5";
    }
      public void  calificar(double calificacion ){
        System.out.println("calificando " + titulo);
        if(calificacion >0 && calificacion<5){
            this.calificacion = calificacion;
        }
      }

      public  boolean esPopular(){
        return calificacion >= 4;
      }
}
