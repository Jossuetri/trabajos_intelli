package recursos;

import javax.swing.*;
import java.util.List;

public class Empleado {
    private String nombre;
    private String apellido;
    private int edad;
    private int documentoIdentidad;


    public Empleado(String nombre, int edad, int documentoIdentidad,  String apellido) {
        this.nombre = nombre;
        this.edad = edad;
        this.documentoIdentidad = documentoIdentidad;
        this.apellido = apellido;
    }
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public int getDocumentoIdentidad() {
        return documentoIdentidad;
    }
}
