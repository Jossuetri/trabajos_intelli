package distribucion;

public class CuentaAhorros extends cuenta{

    public CuentaAhorros(String nombre, int numeroCuenta,  double saldo) {
        super(nombre, numeroCuenta,saldo);
    }


    public double getSaldo() {
        return saldo;
    }
    @Override
    public double calcularComision(double cantidad) {
        return cantidad * 0.01; // 1%
    }
}
