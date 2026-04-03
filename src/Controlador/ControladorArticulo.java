package Controlador;

import Procesos.ProcesoArticulo;
import Modelo.Articulo;
import Procesos.ProcesoPrincipal;
import Vista.FormPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorArticulo implements ActionListener {

    Articulo articulo;
    FormPrincipal vista;

    public ControladorArticulo(FormPrincipal vista) throws Exception {
        this.vista = vista;
        this.vista.setVisible(true);
        articulo = new Articulo();
        ProcesoArticulo.presentacion(this.vista);
        this.vista.btnNuevoArticulo.addActionListener(this);
        this.vista.btnGuardarArticulo.addActionListener(this);
        this.vista.btnModificarArticulo.addActionListener(this);
        this.vista.btnEliminarArticulo.addActionListener(this);
        this.vista.btnBuscarArticulo.addActionListener(this);
        ProcesoPrincipal.setImagen(vista.lblArticuloImagen, "src/Imagenes/relleno.png");
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardarArticulo) {
            try {
                ProcesoArticulo.guardarArticulo(vista, articulo);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnNuevoArticulo) {
            ProcesoArticulo.limpiar(vista);
        }
        if (e.getSource() == vista.btnModificarArticulo) {
            try {
                ProcesoArticulo.actualizarArticulo(vista, articulo);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnEliminarArticulo) {
            try {
                ProcesoArticulo.eliminarArticulo(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnBuscarArticulo) {
            try {
                ProcesoArticulo.buscarArticulo(vista, articulo);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }
}
