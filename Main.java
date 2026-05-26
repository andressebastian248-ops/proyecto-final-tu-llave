import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // LOGIN
        String correo;
        String clave;

        System.out.println("====== INICIO DE SESIÓN - TU LLAVE ======");

        // Validar correo (CORREGIDO)
        while (true) {
            System.out.print("Correo (ejemplo@gmail.com): ");
            correo = sc.nextLine();

            if (correo.contains("@") && correo.endsWith(".com")) {
                break;
            } else {
                System.out.println("Correo inválido. Debe contener @ y terminar en .com");
            }
        }

        // Validar contraseña
        while (true) {
            System.out.print("Contraseña (mínimo 4 caracteres): ");
            clave = sc.nextLine();

            if (clave.length() >= 4) {
                break;
            } else {
                System.out.println("Contraseña muy corta.");
            }
        }

        System.out.println("Bienvenido al sistema Tu Llave\n");

        // Objetos
        TarjetaPersonalizada tp = new TarjetaPersonalizada("TP001", 10000);
        TarjetaSubsidio ts = new TarjetaSubsidio("TS001", 5000);

        BiciPublica bici = new BiciPublica();
        ParqueaderoPublico parqueadero = new ParqueaderoPublico();

        // Polimorfismo
        List<Beneficio> servicios = new ArrayList<>();
        servicios.add(tp);
        servicios.add(ts);
        servicios.add(bici);
        servicios.add(parqueadero);

        int opcion;

        do {
            System.out.println("\n====== SISTEMA TU LLAVE ======");
            System.out.println("1. Recargar tarjeta personalizada");
            System.out.println("2. Pagar viaje (Tarjeta Personalizada)");
            System.out.println("3. Pagar viaje (Tarjeta Subsidio)");
            System.out.println("4. Usar bici pública");
            System.out.println("5. Usar parqueadero");
            System.out.println("6. Mostrar saldo");
            System.out.println("7. Probar interfaz (Beneficio)");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {

                case 1:
                    System.out.print("Monto a recargar: $");
                    double monto = sc.nextDouble();
                    tp.recargar(monto);
                    break;

                case 2:
                    tp.pagarViaje(3000);
                    break;

                case 3:
                    ts.pagarViaje(3000);
                    break;

                case 4:
                    bici.alquilarBici(2000);
                    break;

                case 5:
                    parqueadero.pagarParqueo(5000);
                    break;

                case 6:
                    System.out.println("Saldo Tarjeta Personalizada: $" + tp.getSaldo());
                    System.out.println("Saldo Tarjeta Subsidio: $" + ts.getSaldo());
                    break;

                case 7:
                    System.out.println("\n--- Probando Beneficios (Polimorfismo) ---");
                    for (Beneficio b : servicios) {
                        double resultado = b.aplicarDescuento(5000);
                        System.out.println("   Monto final a pagar: $" + resultado);
                        System.out.println("   Ahorro: $" + (5000 - resultado));
                        System.out.println("------------------------");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }
}