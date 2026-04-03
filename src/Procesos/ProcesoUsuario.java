package Procesos;

import Controlador.ControladorPrincipal;
import DAO.DAOUsuarioImpl;
import Modelo.Usuario;
import Vista.FormPrincipal;
import Vista.frmLogin;
import javax.swing.JOptionPane;

public class ProcesoUsuario {

    static DAOUsuarioImpl daoUsuario = new DAOUsuarioImpl();

    public static void ingresar(frmLogin vista, Usuario user) throws Exception {
        if (!obtenerDatos(vista, user)) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        if (!daoUsuario.validarUsuario(user)) {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos");
            return;
        }
        vista.dispose();
        new ControladorPrincipal(new FormPrincipal());
    }

    private static boolean obtenerDatos(frmLogin vista, Usuario user) throws Exception {
        String contraseña = new String(vista.txtContraseñas.getPassword());
        if (contraseña.isEmpty() || vista.txtUsuario.getText().isEmpty()) {
            return false;
        }
        user.setNombre_usuario(vista.txtUsuario.getText());
        user.setContrasenia(contraseña);
        return true;
    }
}
