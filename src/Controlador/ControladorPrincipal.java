package Controlador;

import Procesos.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorPrincipal implements ActionListener {

    FormPrincipal vista;

    public ControladorPrincipal(FormPrincipal fmr) {
        this.vista = fmr;
        vista.setVisible(true);
        this.vista.btnNuevaVenta.addActionListener(this);
        this.vista.btnArticulo.addActionListener(this);
        this.vista.btnClientes.addActionListener(this);
        this.vista.btnProveedor.addActionListener(this);
        this.vista.btnVentas.addActionListener(this);
        this.vista.btnPrincipalVista.addActionListener(this);
        ProcesoPrincipal.setImagen(this.vista.lblLogoPrincipal, "src/Imagenes/logo.png");
        ProcesoPrincipal.setImagen(this.vista.lblCabeceraPrograma, "src/Imagenes/título.png");
        ProcesoPrincipal.setImagen(this.vista.lblMensajePrincipal, "src/Imagenes/mensaje.png");
        vista.tbpPrincipalPantalla.setSelectedIndex(6);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnNuevaVenta) {
            vista.tbpPrincipalPantalla.setSelectedIndex(0);
            try {
                if (controladorVenta == null) {
                    controladorVenta = new ControladorVenta(vista);
                }
            } catch (Exception ex) {
                Logger.getLogger(ControladorPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnArticulo) {
            vista.tbpPrincipalPantalla.setSelectedIndex(1);
            try {
                if (controladorArticulo == null) {
                    controladorArticulo = new ControladorArticulo(vista);
                }else{
                    ProcesoArticulo.mostrarTablaArticulo(vista);
                }
            } catch (Exception ex) {
                Logger.getLogger(ControladorPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnClientes) {
            vista.tbpPrincipalPantalla.setSelectedIndex(2);
            try {
                if (controladorCliente == null) {
                    controladorCliente = new ControladorCliente(vista);
                }else{
                    ProcesoCliente.mostrarTablaCLiente(vista);
                }
            } catch (Exception ex) {
                Logger.getLogger(ControladorPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnProveedor) {
            vista.tbpPrincipalPantalla.setSelectedIndex(3);
            try {
                if (controladorProveedor == null) {
                    controladorProveedor = new ControladorProveedor(vista);
                }else{
                    ProcesoProveedor.mostrarTablaProveedor(vista);
                }
            } catch (Exception ex) {
                Logger.getLogger(ControladorPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if (e.getSource() == vista.btnVentas) {
            vista.tbpPrincipalPantalla.setSelectedIndex(4);
            try {
                ProcesoVenta pv = new ProcesoVenta();
                pv.listarTotalVenta(vista);
            } catch (Exception ex) {
                Logger.getLogger(ControladorPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
        if (e.getSource() == vista.btnPrincipalVista) {
            vista.tbpPrincipalPantalla.setSelectedIndex(6);

        }
    }
    private ControladorVenta controladorVenta = null;
    private ControladorArticulo controladorArticulo = null;
    private ControladorCliente controladorCliente = null;
    private ControladorProveedor controladorProveedor = null;
}
