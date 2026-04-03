package Controlador;

import Modelo.Proveedor;
import Procesos.ProcesoPrincipal;
import Procesos.ProcesoProveedor;
import Vista.FormPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorProveedor implements ActionListener {

    Proveedor proveedor;
    FormPrincipal vista;

    public ControladorProveedor(FormPrincipal vista) throws Exception {
        this.vista = vista;
        this.vista.setVisible(true);
        proveedor = new Proveedor();
        ProcesoProveedor.presentacion(vista);
        this.vista.btnNuevoProveedor.addActionListener(this);
        this.vista.btnGuardarProveedor.addActionListener(this);
        this.vista.btnModificarProveedor.addActionListener(this);
        this.vista.btnEliminarProveedor.addActionListener(this);
        this.vista.btnBuscarProveedor.addActionListener(this);
        ProcesoPrincipal.setImagen(this.vista.lblImgProveedor, "src/Imagenes/relleno.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardarProveedor) {
            try {
                ProcesoProveedor.guardarProveedor(vista, proveedor);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnNuevoProveedor) {
            ProcesoProveedor.limpiar(vista);
        }
        if (e.getSource() == vista.btnModificarProveedor) {
            try {
                ProcesoProveedor.actualizarProveedor(vista, proveedor);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnEliminarProveedor) {
            try {
                ProcesoProveedor.eliminarProveedor(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnBuscarProveedor) {
            try {
                ProcesoProveedor.buscarProveedor(vista, proveedor);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
