abstract class Tarjeta {
    protected String id;
    protected double saldo;

    public Tarjeta(String id, double saldo) {
        this.id = id;
        this.saldo = saldo;
    }

    public String getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }

    // Métodos abstractos
    public abstract void recargar(double monto);
    public abstract void pagarViaje(double tarifa);
}