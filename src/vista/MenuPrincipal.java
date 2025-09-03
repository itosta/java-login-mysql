package vista;

import modelo.Usuario;
import javax.swing.*;

public class MenuPrincipal extends JFrame {

    private JLabel lblBienvenida;
    private JButton btnRegistrar;
    private JButton btnCerrarSesion;
    private JButton btnSalir;

    // Constructor que recibe al usuario logueado
    public MenuPrincipal(Usuario user) {
        setTitle("Menú Principal");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblBienvenida = new JLabel("Bienvenido " + user.getNombre() + " (" + user.getRol() + ")");
        btnRegistrar = new JButton("Registrar Usuario");
        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnSalir = new JButton("Salir");

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        lblBienvenida.setAlignmentX(CENTER_ALIGNMENT);
        btnRegistrar.setAlignmentX(CENTER_ALIGNMENT);
        btnCerrarSesion.setAlignmentX(CENTER_ALIGNMENT);
        btnSalir.setAlignmentX(CENTER_ALIGNMENT);

        panel.add(lblBienvenida);
        panel.add(Box.createVerticalStrut(20));
        panel.add(btnRegistrar);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnCerrarSesion);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnSalir);

        add(panel);

        // Acciones de los botones
        btnRegistrar.addActionListener(e -> {
            new RegistrarUsuario().setVisible(true);
        });


        btnCerrarSesion.addActionListener(e -> {
            this.dispose(); // cerrar menú
            new Login().setVisible(true); // volver a login
        });

        btnSalir.addActionListener(e -> {
            System.exit(0); // cerrar el programa
        });
    }
}
