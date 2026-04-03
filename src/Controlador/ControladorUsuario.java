package Controlador;

import Modelo.Usuario;
import Procesos.ProcesoPrincipal;
import Procesos.ProcesoUsuario;
import Vista.frmLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorUsuario implements ActionListener {

    frmLogin vista;
    Usuario user;

    public ControladorUsuario(frmLogin vista) {
        this.vista = vista;
        user = new Usuario();
        this.vista.setVisible(true);
        this.vista.btnIngresar.addActionListener(this);
        this.vista.btnSalirPrincipal.addActionListener(this);
        ProcesoPrincipal.setImagen(this.vista.lblLogoLogin, "src/Imagenes/logo.png");
        ProcesoPrincipal.setImagen(vista.lblPalabraLogin, "src/Imagenes/LOGIN.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnIngresar) {
            try {
                ProcesoUsuario.ingresar(vista, user);               
            } catch (Exception ex) {
                Logger.getLogger(ControladorUsuario.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnSalirPrincipal) {
            System.exit(0);
        }
    }
}
