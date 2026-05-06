package distribucion;

public interface Transaccional {
    void depositar(int cantidad);
    void retirar(int cantidad);
    void  realizar(String tipo , int  cantidad);
}
