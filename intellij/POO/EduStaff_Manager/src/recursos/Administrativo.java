package recursos;

public class Administrativo extends Empleado{
    private String cargoDesempenho;
    public Administrativo(String nombre,String apellido, int edad, int documentoIdentidad) {
        super(nombre, edad, documentoIdentidad,apellido);
    }

}
