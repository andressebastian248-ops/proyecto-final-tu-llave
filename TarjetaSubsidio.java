public class TarjetaSubsidio implements Beneficio {
    private String id;
    private double saldo;
    
    public TarjetaSubsidio(String id, double saldoInicial) {
        this.id = id;
        this.saldo = saldoInicial;
    }
    
    public void pagarViaje(double costo) {
        double subsidio = costo * 0.50;
        double aPagar = costo - subsidio;
        
        if (saldo >= aPagar) {
            saldo -= aPagar;
            System.out.println("Viaje pagado con subsidio");
            System.out.println("   Pagaste: $" + aPagar);
            System.out.println("   Subsidio: $" + subsidio);
            System.out.println("   Saldo restante: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente. Necesitas: $" + aPagar);
        }
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.50;
        System.out.println("Tarjeta Subsidio - 50% descuento");
        return monto - descuento;
    }
}