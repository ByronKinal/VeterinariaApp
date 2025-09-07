package org.byronpineda.model;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.byronpineda.database.Conexion;

public class RegistroUsuarios {
    
    private static List<Usuario> usuarios = new ArrayList<>();
    private static Connection conexion = Conexion.getInstancia().getConexion();

    public static void registroNuevo(String nombreUsuario, String contraseña) {
        if (nombreUsuario.isEmpty() || contraseña.isEmpty()) {
            throw new IllegalArgumentException("Nombre de usuario y contraseña son requeridos");
        }
        
        // 1. Guardar en el ArrayList
        Usuario nuevoUsuario = new Usuario(nombreUsuario, contraseña);
        usuarios.add(nuevoUsuario);
        
        // 2. Guardar en la base de datos
        guardarEnBaseDatos(nombreUsuario, contraseña);
    }

    private static void guardarEnBaseDatos(String usuario, String contraseña) {
        String sql = "{call sp_agregarregistro(?, ?)}";
        
        try (CallableStatement cstmt = conexion.prepareCall(sql)) {
            cstmt.setString(1, usuario);
            cstmt.setString(2, contraseña);
            cstmt.execute();
        } catch (SQLException ex) {
            System.err.println("Error al guardar en BD: " + ex.getMessage());
            throw new RuntimeException("Error en el registro", ex);
        }
    }

    public static boolean verificar(String usuario, String contraseña) {
        // 1. Verificar en el ArrayList
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario)) {
                return u.getContraseña().equals(contraseña);
            }
        }
        
        // 2. Si no está en memoria, verificar en BD
        return verificarEnBaseDatos(usuario, contraseña);
    }

    private static boolean verificarEnBaseDatos(String usuario, String contraseña) {
        String sql = "{call sp_obtenerregistroporusuario(?)}";
        
        try (CallableStatement cstmt = conexion.prepareCall(sql)) {
            cstmt.setString(1, usuario);
            try (var rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("contraseña").equals(contraseña);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al verificar: " + ex.getMessage());
        }
        return false;
    }

    public static boolean existeUsuario(String usuario) {
        // 1. Verificar en el ArrayList
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario)) {
                return true;
            }
        }
        
        // 2. Verificar en BD
        return existeEnBaseDatos(usuario);
    }

    private static boolean existeEnBaseDatos(String usuario) {
        String sql = "{call sp_obtenerregistroporusuario(?)}";
        
        try (CallableStatement cstmt = conexion.prepareCall(sql)) {
            cstmt.setString(1, usuario);
            try (var rs = cstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            System.err.println("Error al verificar existencia: " + ex.getMessage());
        }
        return false;
    }

    // Clase interna Usuario
    static class Usuario {
        private final String usuario;
        private final String contraseña;

        public Usuario(String usuario, String contraseña) {
            this.usuario = usuario;
            this.contraseña = contraseña;
        }

        public String getUsuario() {
            return usuario;
        }

        public String getContraseña() {
            return contraseña;
        }
    }
}