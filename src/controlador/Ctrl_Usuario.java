package controlador;

import conexion.Conexion;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Ctrl_Usuario {

    public boolean loginUser(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();

        String sql = "SELECT usuario, password, nombre, rol FROM usuarios WHERE usuario=? AND password=?";
        try {
            PreparedStatement pst = cn.prepareStatement(sql);
            pst.setString(1, objeto.getUsuario());
            pst.setString(2, objeto.getPassword());
            ResultSet rs = pst.executeQuery();

            if(rs.next()){
                // Si encontró usuario válido, llenamos los datos
                objeto.setNombre(rs.getString("nombre"));
                objeto.setRol(rs.getString("rol"));
                respuesta = true;
            }
            cn.close();
        } catch (Exception e) {
            System.out.println("Error al iniciar sesión: " + e);
        }
        return respuesta;
    }
}
