import distribucion.CuentaAhorros;
import distribucion.CuentaCorriente;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CuentaAhorros cuenta01 = new CuentaAhorros("jossue", 54201,2000000);
        cuenta01.depositar(1000);
        System.out.println(cuenta01.getSaldo());

        CuentaCorriente cuentacr01= new CuentaCorriente("alejo" ,2355, 250000.355);

    }
}