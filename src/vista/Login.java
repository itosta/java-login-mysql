package vista;

import controlador.Ctrl_Usuario;
import modelo.Usuario;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;

public Login() {
    setTitle("Sistema de Login");
    setSize(300, 200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    txtUsuario = new JTextField(15);
    txtPassword = new JPasswordField(15);
    btnLogin = new JButton("Iniciar Sesión");

    JPanel panel = new JPanel();
    panel.add(new JLabel("Usuario:"));
    panel.add(txtUsuario);
    panel.add(new JLabel("Contraseña:"));
    panel.add(txtPassword);
    panel.add(btnLogin);

    add(panel);

    // Acción del botón
    btnLogin.addActionListener(e -> login());

    // Detectar ENTER en campo usuario
    txtUsuario.addKeyListener(new KeyAdapter() {
        public void keyPressed(KeyEvent e) {
            if(e.getKeyCode() == KeyEvent.VK_ENTER){
                login();
            }
        }
    });

    // Detectar ENTER en campo contraseña
    txtPassword.addKeyListener(new KeyAdapter() {
        public void keyPressed(KeyEvent e) {
            if(e.getKeyCode() == KeyEvent.VK_ENTER){
                login();
            }
        }
    });

    // 👉 Poner foco en el campo usuario al abrir
    txtUsuario.requestFocusInWindow();
}


    // Método de login (para no repetir código)
    private void login(){
        String usuario = txtUsuario.getText();
        String password = String.valueOf(txtPassword.getPassword());

        Usuario user = new Usuario(usuario, password);
        Ctrl_Usuario control = new Ctrl_Usuario();

        if(control.loginUser(user)){
            this.dispose(); // cerrar login
            new MenuPrincipal(user).setVisible(true); // abrir menú
        } else {
            JOptionPane.showMessageDialog(this, "❌ Usuario o contraseña incorrectos.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}
