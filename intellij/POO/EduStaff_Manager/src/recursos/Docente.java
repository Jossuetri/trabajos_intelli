package recursos;

public class Docente extends Empleado{
    private String codigoDocente;
    private String programa;
    public Docente(String nombre,String apellido, int edad, int documentoIdentidad, String codigoDocente, String programa) {
        super(nombre, edad, documentoIdentidad,apellido);
        this.codigoDocente = codigoDocente;
        this.programa = programa;
    }

    public String getPrograma() {
        return programa;
    }
}
