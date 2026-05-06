package recursos;

import java.util.ArrayList;
import java.util.List;

public class gestionEmpleados {
    //listas de cada uno para recorrer
    private List<Docente> docentes = new ArrayList<>();
    //private List<Empleado> empleados;
    private List<Administrativo> administrativos = new ArrayList<>();

    // metodo para agregar cada Administrativo
    public void agregarAdmistrativo(Administrativo a){
        administrativos.add(a);
    }

    // metodo para agregar cada docente
    public void agregarDocente(Docente d){
        docentes.add(d);
    }


    //filtrar docentes_programa
    public List<String> filtrarPrograma(String program ) {
        List<String> nombres = new ArrayList<>();
        for (Docente d : docentes) {
            if (d.getPrograma().equals(program)) {
                nombres.add(d.getNombre());
            }
        }
        return  nombres;
    }

    //listadon de Administrativos
    public List<String> filtrarAdministrativos() {
        administrativos.sort((a, b) -> a.getApellido().compareTo(b.getApellido()));

        List<String> apellidos = new ArrayList<>();{
            for (Administrativo d : administrativos) {
                apellidos.add(d.getApellido());
            }
        }
        return apellidos;
    }

    //buscardor por cedula
    public void filtrarPorCedula(int cedulaABuscar) {
        boolean encontrado = false;

        // Recorremos la lista de administrativos uno por uno
        for (Administrativo a : administrativos) {
            // Comparamos el documento (int) con '=='
            if (a.getDocumentoIdentidad() == cedulaABuscar) {
                System.out.println("--- Datos Encontrados ---");
                System.out.println("Nombre: " + a.getNombre());
                System.out.println("Apellido: " + a.getApellido());
                System.out.println("Edad: " + a.getEdad());
                encontrado = true;
                break; // Detenemos el bucle porque ya lo encontramos
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró personal con la cédula: " + cedulaABuscar);
        }
    }

}
