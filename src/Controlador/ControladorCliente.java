package Controlador;

import Modelo.Cliente;
import Procesos.ProcesoCliente;
import Procesos.ProcesoPrincipal;
import Vista.FormPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorCliente implements ActionListener {

    Cliente cliente;
    FormPrincipal vista;

    public ControladorCliente(FormPrincipal vista) throws Exception {
        this.vista = vista;
        this.vista.setVisible(true);
        cliente = new Cliente();
        ProcesoCliente.presentacion(vista);
        this.vista.btnNuevoCliente.addActionListener(this);
        this.vista.btnGuardarCliente.addActionListener(this);
        this.vista.btnModificarCliente.addActionListener(this);
        this.vista.btnEliminarCliente.addActionListener(this);
        this.vista.btnBuscarCliente.addActionListener(this);
        ProcesoPrincipal.setImagen(this.vista.lblClicli, "src/Imagenes/clicli.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardarCliente) {
            try {
                ProcesoCliente.guardarCLiente(vista, cliente);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnNuevoCliente) {
            ProcesoCliente.limpiar(vista);
        }
        if (e.getSource() == vista.btnModificarCliente) {
            try {
                ProcesoCliente.actualizarCliente(vista, cliente);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnEliminarCliente) {
            try {
                ProcesoCliente.eliminarCliente(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnBuscarCliente) {
            try {
                ProcesoCliente.buscarCliente(vista, cliente);
            } catch (Exception ex) {
                Logger.getLogger(ControladorCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
