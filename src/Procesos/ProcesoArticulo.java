package Procesos;

import DAO.DAOArticuloImpl;
import Modelo.Articulo;
import Vista.FormPrincipal;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProcesoArticulo {

    static DAOArticuloImpl daoArticulo = new DAOArticuloImpl();

    public static void guardarArticulo(FormPrincipal vista, Articulo articulo) throws Exception {
        if (vista.txtNombreArticulo.getText().isEmpty() || vista.txtCodigoArticulo.getText().isEmpty() || vista.txtPrecioArticulo.getText().isEmpty()
                || vista.txtCantidadArticulo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        List<Articulo> lista = daoArticulo.listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equalsIgnoreCase(vista.txtCodigoArticulo.getText())) {
                JOptionPane.showMessageDialog(vista, "No pueden ver 2 codigos iguales");
                return;
            }
        }

        articulo.setCodigo(vista.txtCodigoArticulo.getText());
        articulo.setNombre(vista.txtNombreArticulo.getText());
        articulo.setPrecio(Double.parseDouble(vista.txtPrecioArticulo.getText()));
        articulo.setStock(Integer.parseInt(vista.txtCantidadArticulo.getText()));
        articulo.setNombreProveedor(vista.cbxProveedorArticulo.getSelectedItem().toString());
        articulo.setCategoria(vista.cbxCategoriaArticulo.getSelectedItem().toString());

        daoArticulo.registrar(articulo);
        mostrarTablaArticulo(vista);
        limpiar(vista);
        return;
    }

    public static void actualizarArticulo(FormPrincipal vista, Articulo articulo) throws Exception {
        if ("".equals(vista.txtCodigoArticulo.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo Codigo");
            return;
        }
        if (vista.txtNombreArticulo.getText().isEmpty() || vista.txtCodigoArticulo.getText().isEmpty() || vista.txtPrecioArticulo.getText().isEmpty()
                || vista.txtCantidadArticulo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        articulo.setCodigo(vista.txtCodigoArticulo.getText());
        articulo.setNombre(vista.txtNombreArticulo.getText());
        articulo.setPrecio(Double.parseDouble(vista.txtPrecioArticulo.getText()));
        articulo.setStock(Integer.parseInt(vista.txtCantidadArticulo.getText()));
        articulo.setNombreProveedor(vista.cbxProveedorArticulo.getSelectedItem().toString());
        articulo.setCategoria(vista.cbxCategoriaArticulo.getSelectedItem().toString());

        daoArticulo.modificar(articulo);
        mostrarTablaArticulo(vista);
    }

    public static void eliminarArticulo(FormPrincipal vista) throws Exception {
        String codigo = vista.txtCodigoArticulo.getText();
        if ("".equals(codigo)) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }
        daoArticulo.eliminar(codigo);
        mostrarTablaArticulo(vista);
        limpiar(vista);
    }

    public static void buscarArticulo(FormPrincipal vista, Articulo articulo) throws Exception {
        if ("".equals(vista.txtCodigoArticulo.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }
        articulo = daoArticulo.buscarCodigo(vista.txtCodigoArticulo.getText());
        vista.txtCodigoArticulo.setText(articulo.getCodigo());
        vista.txtNombreArticulo.setText(articulo.getNombre());
        vista.txtPrecioArticulo.setText(Double.toString(articulo.getPrecio()));
        vista.txtCantidadArticulo.setText(Integer.toString(articulo.getStock()));
        vista.cbxProveedorArticulo.setSelectedItem(articulo.getNombreProveedor());
        vista.cbxCategoriaArticulo.setSelectedItem(articulo.getCategoria());
    }

    public static void presentacion(FormPrincipal vista) throws Exception {
        mostrarTablaArticulo(vista);
        vista.cbxProveedorArticulo.removeAllItems();
        vista.cbxCategoriaArticulo.removeAllItems();
        daoArticulo.agregarProveedor(vista.cbxProveedorArticulo);
        daoArticulo.agregarCategoria(vista.cbxCategoriaArticulo);
    }

    public static void limpiar(FormPrincipal vista) {
        vista.txtCodigoArticulo.setText("");
        vista.txtNombreArticulo.setText("");
        vista.txtPrecioArticulo.setText("");
        vista.txtCantidadArticulo.setText("");
        vista.cbxProveedorArticulo.setSelectedIndex(0);
        vista.cbxCategoriaArticulo.setSelectedIndex(0);
    }

    public static void mostrarTablaArticulo(FormPrincipal vista) throws Exception {
        List<Articulo> lista = daoArticulo.listar();
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaArticulo.getModel();
        modelo.setRowCount(0);
        Object[] obj = new Object[7];
        for (int i = 0; i < lista.size(); i++) {
            obj[0] = lista.get(i).getId_articulo();
            obj[1] = lista.get(i).getCodigo();
            obj[2] = lista.get(i).getNombre();
            obj[3] = lista.get(i).getPrecio();
            obj[4] = lista.get(i).getStock();
            obj[5] = lista.get(i).getCategoria();
            obj[6] = lista.get(i).getNombreProveedor();
            modelo.addRow(obj);
        }
        vista.tblTablaArticulo.setModel(modelo);
    }

}
