public class TarjetaPersonalizada implements Beneficio {
    private String id;
    private double saldo;
    
    public TarjetaPersonalizada(String id, double saldoInicial) {
        this.id = id;
        this.saldo = saldoInicial;
    }
    
    public void recargar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Recarga exitosa. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Monto inválido");
        }
    }
    
    public void pagarViaje(double costo) {
        if (saldo >= costo) {
            saldo -= costo;
            System.out.println("Viaje pagado. Saldo restante: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente. Necesitas: $" + costo);
        }
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.10;
        System.out.println("Tarjeta Personalizada - 10% descuento");
        return monto - descuento;
    }
}