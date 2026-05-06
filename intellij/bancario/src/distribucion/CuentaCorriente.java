package distribucion;

public class CuentaCorriente extends cuenta{

    private int comsionFija;
    public CuentaCorriente(String nombre, int numeroCuenta,  double saldo) {
        super(nombre, numeroCuenta, saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public double calcularComision(double cantidad) {
        return comsionFija;
    }

}
