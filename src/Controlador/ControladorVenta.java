package Controlador;

import Procesos.ProcesoVenta;
import Vista.FormPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorVenta implements ActionListener {

    FormPrincipal vista;

    public ControladorVenta(FormPrincipal vista) throws Exception {
        this.vista = vista;
        pv.presentacion(vista);
        this.vista.btnAgregarTabla.addActionListener(this);
        this.vista.btnBorrarTabla.addActionListener(this);
        this.vista.btnBuscarClienteVenta.addActionListener(this);
        this.vista.btnBuscarArticuloVenta.addActionListener(this);
        this.vista.btnGuardarVenta.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnBuscarClienteVenta) {
            try {
                pv.buscarCliente(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorVenta.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnBuscarArticuloVenta) {
            try {
                pv.buscarArticulo(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorVenta.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == vista.btnGuardarVenta) {
            try {
                pv.guardarVenta(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorVenta.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnAgregarTabla) {
            pv.mostrarTabla(vista);
        }
        if (e.getSource() == vista.btnBorrarTabla) {
            pv.eliminarProductoTabla(vista);
        }
    }
    
    ProcesoVenta pv = new ProcesoVenta();
}
