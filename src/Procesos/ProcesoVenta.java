package Procesos;

import Controlador.ExportarPDF;
import DAO.*;
import Modelo.Articulo;
import Modelo.Cliente;
import Modelo.DetalleVenta;
import Modelo.Venta;
import Vista.FormPrincipal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProcesoVenta {

    DAOVentaImpl daoVenta = new DAOVentaImpl();
    DAOArticuloImpl daoArticulo = new DAOArticuloImpl();
    DAOClienteImpl daoCliente = new DAOClienteImpl();
    LocalDate fechaActual = LocalDate.now();

    public void guardarVenta(FormPrincipal vista) throws Exception {
        String codigo = vista.txtDniVenta.getText();
        String nombre = vista.txtNombreClienteVenta.getText();
        if (codigo.equalsIgnoreCase("") || nombre.equalsIgnoreCase("")) {
            JOptionPane.showMessageDialog(vista, "Debe de Ingresar un Cliente");
            return;
        }
        Venta venta = new Venta();
        try {

            Date fecha = Date.valueOf(fechaActual);
            venta.setNombrecliente(nombre);
            venta.setMetodoPago(vista.cbxMetodoPagoVenta.getSelectedItem().toString());
            venta.setFecha(fecha);
            venta.setTotal_venta(total);

            int idVenta = daoVenta.registrar(venta);

            List<DetalleVenta> detalles = new ArrayList<>();
            for (int i = 0; i < vista.tblTablaVenta.getRowCount(); i++) {
                DetalleVenta d = new DetalleVenta();
                d.setId_venta(idVenta);
                d.setCodigoArticulo(vista.tblTablaVenta.getValueAt(i, 1).toString());
                d.setCantidad(Integer.parseInt(vista.tblTablaVenta.getValueAt(i, 3).toString()));
                d.setPrecio_unitario(Double.parseDouble(vista.tblTablaVenta.getValueAt(i, 4).toString()));
                detalles.add(d);
            }
            daoVenta.registrarDetalleVenta(detalles);

            String numeroFactura = String.format("001-%05d", idVenta);
            ExportarPDF.generarFacturaPDF(codigo, numeroFactura, vista);
            limpiarCamposCliente(vista);
            limpiarCamposVenta(vista);
            limpiarTablaVenta(vista);
            vista.lblMontoDineroVenta.setText("----------");
            return;
        } catch (Exception e) {
            if (e.getMessage().contains("Stock insuficiente")) {
                JOptionPane.showMessageDialog(vista, "Error: " + e.getMessage());
            } else {
                throw e;
            }
        }
    }

    public void mostrarTabla(FormPrincipal vista) {

        if (vista.txtArticuloVenta.getText().equalsIgnoreCase("")) {
            JOptionPane.showMessageDialog(vista, "Ingrese un Articulo para agregar a la Tabla");
            return;
        }

        if (vista.txtCantidadVenta.getText().equalsIgnoreCase("")) {
            JOptionPane.showMessageDialog(vista, "Ingrese la Cantidad del Articulo");
            return;
        }

        String codigo = vista.txtCodigoVenta.getText().trim();
        int stock = Integer.parseInt(vista.txtStockVenta.getText());
        String articulo = vista.txtArticuloVenta.getText();
        int cantidad = Integer.parseInt(vista.txtCantidadVenta.getText());
        double precio = Double.parseDouble(vista.txtPrecioVenta.getText());
        double total = cantidad * precio;

        if (stock < cantidad) {
            JOptionPane.showMessageDialog(vista, "Stock no disponible");
            return;
        }

        if (productoRegistrado(vista, codigo)) {
            JOptionPane.showMessageDialog(vista, "El producto ya está registrado");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaVenta.getModel();
        Object[] fila = {modelo.getRowCount() + 1, codigo, articulo, cantidad, precio, total};
        modelo.addRow(fila);
        totalPagar(vista);
        limpiarCamposVenta(vista);
        return;
    }

    public void eliminarProductoTabla(FormPrincipal vista) {
        int filaSeleccionada = vista.tblTablaVenta.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila para eliminar.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaVenta.getModel();
        modelo.removeRow(vista.tblTablaVenta.getSelectedRow());
        totalPagar(vista);
    }

    double total;

    private void totalPagar(FormPrincipal vista) {
        total = 0;
        double suma = 0;
        for (int i = 0; i < vista.tblTablaVenta.getRowCount(); i++) {
            suma = Double.parseDouble(String.valueOf(vista.tblTablaVenta.getModel().getValueAt(i, 5)));
            total += suma;
        }
        vista.lblMontoDineroVenta.setText(String.format("%.2f", total));

    }

    private boolean productoRegistrado(FormPrincipal vista, String codigo) {
        for (int i = 0; i < vista.tblTablaVenta.getRowCount(); i++) {
            if (vista.tblTablaVenta.getValueAt(i, 1).toString().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    public void buscarCliente(FormPrincipal vista) throws Exception {
        Cliente cliente = new Cliente();
        if ("".equals(vista.txtDniVenta.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }

        List<Cliente> lista = daoCliente.listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getDni().equals(vista.txtDniVenta.getText())) {
                cliente = lista.get(i);
                vista.txtNombreClienteVenta.setText(cliente.getNombre());
                return;
            }
        }
        JOptionPane.showMessageDialog(vista, "ERROR: DNI no Encontrado");

    }

    public void buscarArticulo(FormPrincipal vista) throws Exception {
        Articulo articulo = new Articulo();
        if ("".equals(vista.txtCodigoVenta.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo Codigo");
            return;
        }
        List<Articulo> lista = daoArticulo.listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equals(vista.txtCodigoVenta.getText())) {
                articulo = lista.get(i);
                vista.txtCodigoVenta.setText(articulo.getCodigo());
                vista.txtArticuloVenta.setText(articulo.getNombre());
                vista.txtPrecioVenta.setText(Double.toString(articulo.getPrecio()));
                vista.txtStockVenta.setText(Integer.toString(articulo.getStock()));
                return;
            }
        }
        JOptionPane.showMessageDialog(vista, "ERROR: Articulo no Encontrado");
    }

    public void presentacion(FormPrincipal vista) throws Exception {
        vista.cbxMetodoPagoVenta.removeAllItems();
        daoVenta.agregarMetodoPago(vista.cbxMetodoPagoVenta);
        listarTotalVenta(vista);
    }

    private void limpiarCamposVenta(FormPrincipal vista) {
        vista.txtCodigoVenta.setText("");
        vista.txtArticuloVenta.setText("");
        vista.txtCantidadVenta.setText("");
        vista.txtPrecioVenta.setText("");
        vista.txtStockVenta.setText("");
        vista.txtCodigoVenta.requestFocus();
    }

    private void limpiarCamposCliente(FormPrincipal vista) {
        vista.txtDniVenta.setText("");
        vista.txtNombreClienteVenta.setText("");
    }

    private void limpiarTablaVenta(FormPrincipal vista) {
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaVenta.getModel();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0); // Siempre elimina la primera fila
        }
    }

    public void listarTotalVenta(FormPrincipal vista) throws Exception {
        List<Venta> lista = daoVenta.listar();
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaDatosVentaTotales.getModel();
        modelo.setRowCount(0);
        Object[] obj = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            obj[0] = lista.get(i).getId_venta();
            obj[1] = lista.get(i).getNombrecliente();
            obj[2] = lista.get(i).getMetodoPago();
            obj[3] = lista.get(i).getFecha();
            obj[4] = lista.get(i).getTotal_venta();
            modelo.addRow(obj);
        }
        vista.tblTablaDatosVentaTotales.setModel(modelo);
    }
}
