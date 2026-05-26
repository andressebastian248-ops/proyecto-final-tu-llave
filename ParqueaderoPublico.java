public class ParqueaderoPublico implements Beneficio {
    public void pagarParqueo(double costo) {
        System.out.println("Parqueo pagado");
        System.out.println("   Costo: $" + costo);
        System.out.println("   Gracias por usar nuestro servicio");
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.15;
        System.out.println("Parqueadero Público - 15% descuento");
        return monto - descuento;
    }

    public void pagar(double costo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'pagar'");
    }
}