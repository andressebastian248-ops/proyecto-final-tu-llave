public class BiciPublica implements Beneficio {
    public void alquilarBici(double costo) {
        System.out.println("🚲 Bici alquilada");
        System.out.println("   Costo: $" + costo);
        System.out.println("   ¡Disfruta tu viaje!");
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.20;
        System.out.println("🚲 Bici Pública - 20% descuento");
        return monto - descuento;
    }
}