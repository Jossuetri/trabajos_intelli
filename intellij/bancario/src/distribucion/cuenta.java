package distribucion;

import java.util.ArrayList;
import java.util.List;

public abstract class cuenta {
    private  String nombre;
    private  int numeroCuenta;
    protected  int saldo;
    private OrderStatus status;

    List<cuenta> cuentas = new ArrayList<>();

    public abstract double calcularComision(double cantidad);

    public cuenta(String nombre, int numeroCuenta,  double saldo) {
        if (saldo<= 0){
            throw  new IllegalArgumentException("Saldo insuficiente");
        }
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.saldo = (int) saldo;
        this.status = OrderStatus.NEW;
    }

    public void depositar(int ingreso) {

        if (saldo<= 0){
            throw  new IllegalArgumentException("Saldo insuficiente");
        }
    }


    public void Retirar(int cantidad) throws SaldoInsuficienteException {


        if (cantidad <= 0){
            throw  new SaldoInsuficienteException("Saldo insuficiente");
        }

        double comision = calcularComision(cantidad);

        if (saldo < cantidad + comision) {
            throw new SaldoInsuficienteException("Fondos insuficientes");
        }
        saldo = (int) (saldo - (cantidad + comision));
        System.out.println("retiro exitoso");
    }

    // listas




}
