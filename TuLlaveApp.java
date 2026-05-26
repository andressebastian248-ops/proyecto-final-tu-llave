import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TuLlaveApp {
    
    private static TarjetaPersonalizada tp;
    private static TarjetaSubsidio ts;
    private static BiciPublica bici;
    private static ParqueaderoPublico parque;
    private static JFrame ventana;
    
    public static void main(String[] args) {
        // Inicializar objetos
        tp = new TarjetaPersonalizada("TP001", 10000);
        ts = new TarjetaSubsidio("TS001", 5000);
        bici = new BiciPublica();
        parque = new ParqueaderoPublico();
        
        // Mostrar login
        mostrarLogin();
    }
    
    // VENTANA DE LOGIN
    private static void mostrarLogin() {
        ventana = new JFrame("Tu Llave - Login");
        ventana.setSize(400, 300);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(41, 128, 185));
        
        JLabel titulo = new JLabel("SISTEMA TU LLAVE");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(120, 30, 200, 30);
        panel.add(titulo);
        
        JLabel userLbl = new JLabel("Usuario:");
        userLbl.setForeground(Color.WHITE);
        userLbl.setBounds(80, 100, 80, 25);
        panel.add(userLbl);
        
        JTextField userTxt = new JTextField();
        userTxt.setBounds(160, 100, 150, 25);
        panel.add(userTxt);
        
        JLabel passLbl = new JLabel("Contraseña:");
        passLbl.setForeground(Color.WHITE);
        passLbl.setBounds(80, 140, 80, 25);
        panel.add(passLbl);
        
        JPasswordField passTxt = new JPasswordField();
        passTxt.setBounds(160, 140, 150, 25);
        panel.add(passTxt);
        
        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(150, 200, 100, 30);
        btnLogin.setBackground(new Color(46, 204, 113));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.addActionListener(e -> {
            String user = userTxt.getText();
            String pass = new String(passTxt.getPassword());
            
            if (user.contains("@") && user.endsWith(".com") && pass.length() >= 4) {
                ventana.dispose();
                mostrarMenu();
            } else {
                JOptionPane.showMessageDialog(ventana, 
                    "Usuario debe tener @ y .com\nContraseña mínimo 4 caracteres",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(btnLogin);
        
        ventana.add(panel);
        ventana.setVisible(true);
    }
    
    // MENÚ PRINCIPAL
    private static void mostrarMenu() {
        ventana = new JFrame("Tu Llave - Menú");
        ventana.setSize(450, 550);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(236, 240, 241));
        
        JLabel titulo = new JLabel("MENÚ DE OPCIONES");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(41, 128, 185));
        titulo.setBounds(140, 20, 200, 30);
        panel.add(titulo);
        
        // Botones
        JButton btn1 = crearBoton(" Recargar Tarjeta", 80);
        JButton btn2 = crearBoton(" Pagar Viaje", 140);
        JButton btn3 = crearBoton(" Alquilar Bici", 200);
        JButton btn4 = crearBoton(" Pagar Parqueadero", 260);
        JButton btn5 = crearBoton(" Ver Saldo", 320);
        JButton btn6 = crearBoton(" Ver Beneficios", 380);
        JButton btn7 = crearBoton(" Salir", 440);
        
        btn1.addActionListener(e -> recargarTarjeta());
        btn2.addActionListener(e -> pagarViaje());
        btn3.addActionListener(e -> alquilarBici());
        btn4.addActionListener(e -> pagarParqueadero());
        btn5.addActionListener(e -> verSaldo());
        btn6.addActionListener(e -> verBeneficios());
        btn7.addActionListener(e -> System.exit(0));
        
        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);
        panel.add(btn4);
        panel.add(btn5);
        panel.add(btn6);
        panel.add(btn7);
        
        ventana.add(panel);
        ventana.setVisible(true);
    }
    
    private static JButton crearBoton(String texto, int y) {
        JButton btn = new JButton(texto);
        btn.setBounds(100, y, 250, 40);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        return btn;
    }
    
    // RECARGAR
    private static void recargarTarjeta() {
        String montoStr = JOptionPane.showInputDialog(ventana, "¿Cuánto deseas recargar?");
        if (montoStr != null) {
            double monto = Double.parseDouble(montoStr);
            tp.recargar(monto);
            JOptionPane.showMessageDialog(ventana, " Recarga exitosa\nNuevo saldo: $" + tp.getSaldo());
        }
    }
    
    // PAGAR VIAJE
    private static void pagarViaje() {
        String[] opciones = {"Tarjeta Personalizada (10% desc)", "Tarjeta Subsidio (50% desc)"};
        int opcion = JOptionPane.showOptionDialog(ventana, "Selecciona tu tarjeta:", "Pagar Viaje",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        
        String costoStr = JOptionPane.showInputDialog(ventana, "Costo del viaje:");
        if (costoStr != null) {
            double costo = Double.parseDouble(costoStr);
            if (opcion == 0) {
                tp.pagarViaje(costo);
                JOptionPane.showMessageDialog(ventana, " Viaje pagado con Tarjeta Personalizada\nSaldo restante: $" + tp.getSaldo());
            } else if (opcion == 1) {
                ts.pagarViaje(costo);
                JOptionPane.showMessageDialog(ventana, " Viaje pagado con Tarjeta Subsidio\nSaldo restante: $" + ts.getSaldo());
            }
        }
    }
    
    // ALQUILAR BICI
    private static void alquilarBici() {
        String costoStr = JOptionPane.showInputDialog(ventana, "Costo del alquiler de bici:");
        if (costoStr != null) {
            double costo = Double.parseDouble(costoStr);
            bici.alquilarBici(costo);
            JOptionPane.showMessageDialog(ventana, "🚲 Bici alquilada con 20% descuento");
        }
    }
    
    // PAGAR PARQUEADERO
    private static void pagarParqueadero() {
        String costoStr = JOptionPane.showInputDialog(ventana, "Costo del parqueadero:");
        if (costoStr != null) {
            double costo = Double.parseDouble(costoStr);
            parque.pagar(costo);
            JOptionPane.showMessageDialog(ventana, " Parqueo pagado con 15% descuento");
        }
    }
    
    // VER SALDO
    private static void verSaldo() {
        JOptionPane.showMessageDialog(ventana, 
            " Tarjeta Personalizada: $" + tp.getSaldo() + 
            "\n Tarjeta Subsidio: $" + ts.getSaldo());
    }
    
    // VER BENEFICIOS
    private static void verBeneficios() {
        String mensaje = " BENEFICIOS DEL SISTEMA \n\n";
        mensaje += "1. Tarjeta Personalizada: 10% descuento en viajes\n";
        mensaje += "2. Tarjeta Subsidio: 50% subsidio en viajes\n";
        mensaje += "3. Bici Pública: 20% descuento en alquiler\n";
        mensaje += "4. Parqueadero: 15% descuento en parqueo\n\n";
        mensaje += "¡Todos implementan la interfaz Beneficio!";
        
        JOptionPane.showMessageDialog(ventana, mensaje);
    }
}