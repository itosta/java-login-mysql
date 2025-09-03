package vista;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;

public class RegistrarUsuario extends JFrame {

    private JTextField txtUsuario, txtNombre;
    private JPasswordField txtPassword;
    private JComboBox<String> comboRol;
    private JButton btnGuardar;

    public RegistrarUsuario() {
        setTitle("Registrar Usuario");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // solo cierra esta ventana
        setLocationRelativeTo(null);

        // Componentes
        JLabel lblUsuario = new JLabel("Usuario:");
        JLabel lblPassword = new JLabel("Contraseña:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblRol = new JLabel("Rol:");

        txtUsuario = new JTextField(15);
        txtPassword = new JPasswordField(15);
        txtNombre = new JTextField(15);
        comboRol = new JComboBox<>(new String[]{"usuario", "admin"});
        btnGuardar = new JButton("Guardar");

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblRol);
        panel.add(comboRol);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnGuardar);

        add(panel);

        // Acción botón guardar
        btnGuardar.addActionListener(e -> registrarUsuario());
    }

    private void registrarUsuario() {
        String usuario = txtUsuario.getText();
        String password = String.valueOf(txtPassword.getPassword());
        String nombre = txtNombre.getText();
        String rol = comboRol.getSelectedItem().toString();

        if(usuario.isEmpty() || password.isEmpty() || nombre.isEmpty()){
            JOptionPane.showMessageDialog(this, "⚠️ Todos los campos son obligatorios.");
            return;
        }

        try {
            Connection cn = Conexion.conectar();
            PreparedStatement pst = cn.prepareStatement(
                "INSERT INTO usuarios (usuario, password, nombre, rol) VALUES (?, ?, ?, ?)"
            );
            pst.setString(1, usuario);
            pst.setString(2, password);
            pst.setString(3, nombre);
            pst.setString(4, rol);

            pst.executeUpdate();
            cn.close();

            JOptionPane.showMessageDialog(this, "✅ Usuario registrado con éxito.");
            this.dispose(); // cerrar ventana después de registrar
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error al registrar usuario: " + e);
        }
    }
}
