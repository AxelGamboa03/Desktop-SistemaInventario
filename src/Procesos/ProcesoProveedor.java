package Procesos;

import DAO.DAOProveedorImpl;
import Modelo.Proveedor;
import Vista.FormPrincipal;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProcesoProveedor {

    static DAOProveedorImpl daoProveedor = new DAOProveedorImpl();

    public static void guardarProveedor(FormPrincipal vista, Proveedor proveedor) throws Exception {
        if (vista.txtCodigoProveedor.getText().isEmpty() || vista.txtNombreProveedor.getText().isEmpty() || vista.txtDireccionProveedor.getText().isEmpty()
                || vista.txtTelefonoProveedor.getText().isEmpty() || vista.txtCorreoProveedor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }

        List<Proveedor> lista = daoProveedor.listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equalsIgnoreCase(vista.txtCodigoProveedor.getText())) {
                JOptionPane.showMessageDialog(vista, "No pueden ver 2 Codigos iguales");
                return;
            }
        }
        proveedor.setNombre(vista.txtNombreProveedor.getText());
        proveedor.setDireccion(vista.txtDireccionProveedor.getText());
        proveedor.setTelefono(vista.txtTelefonoProveedor.getText());
        proveedor.setCorreo(vista.txtCorreoProveedor.getText());
        proveedor.setCodigo(vista.txtCodigoProveedor.getText());
        daoProveedor.registrar(proveedor);
        mostrarTablaProveedor(vista);
        limpiar(vista);
    }

    public static void actualizarProveedor(FormPrincipal vista, Proveedor proveedor) throws Exception {
        if ("".equals(vista.txtCodigoProveedor.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo Codigo");
            return;
        }

        if (vista.txtCodigoProveedor.getText().isEmpty() || vista.txtNombreProveedor.getText().isEmpty() || vista.txtDireccionProveedor.getText().isEmpty()
                || vista.txtTelefonoProveedor.getText().isEmpty() || vista.txtCorreoProveedor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        proveedor.setNombre(vista.txtNombreProveedor.getText());
        proveedor.setDireccion(vista.txtDireccionProveedor.getText());
        proveedor.setTelefono(vista.txtTelefonoProveedor.getText());
        proveedor.setCorreo(vista.txtCorreoProveedor.getText());
        proveedor.setCodigo(vista.txtCodigoProveedor.getText());
        daoProveedor.modificar(proveedor);
        mostrarTablaProveedor(vista);

    }

    public static void eliminarProveedor(FormPrincipal vista) throws Exception {
        String codigo = vista.txtCodigoProveedor.getText();
        if ("".equals(codigo)) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo Codigo");
            return;
        }
        daoProveedor.eliminar(codigo);
        mostrarTablaProveedor(vista);
        limpiar(vista);
    }

    public static void buscarProveedor(FormPrincipal vista, Proveedor proveedor) throws Exception {
        if ("".equals(vista.txtCodigoProveedor.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo Codigo");
            return;
        }

        proveedor = daoProveedor.buscarCodigo(vista.txtCodigoProveedor.getText());
        vista.txtNombreProveedor.setText(proveedor.getNombre());
        vista.txtDireccionProveedor.setText(proveedor.getDireccion());
        vista.txtTelefonoProveedor.setText(proveedor.getTelefono());
        vista.txtCorreoProveedor.setText(proveedor.getCorreo());
        vista.txtCodigoProveedor.setText(proveedor.getCodigo());

    }

    public static void presentacion(FormPrincipal vista) throws Exception {
        mostrarTablaProveedor(vista);
    }

    public static void mostrarTablaProveedor(FormPrincipal vista) throws Exception {
        List<Proveedor> lista = daoProveedor.listar();
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaProveedor.getModel();
        modelo.setRowCount(0);
        Object[] obj = new Object[6];
        for (int i = 0; i < lista.size(); i++) {
            obj[0] = lista.get(i).getId_proveedor();
            obj[1] = lista.get(i).getCodigo();
            obj[2] = lista.get(i).getNombre();
            obj[3] = lista.get(i).getDireccion();
            obj[4] = lista.get(i).getTelefono();
            obj[5] = lista.get(i).getCorreo();
            modelo.addRow(obj);
        }
        vista.tblTablaProveedor.setModel(modelo);
    }

    public static void limpiar(FormPrincipal vista) {
        vista.txtNombreProveedor.setText("");
        vista.txtDireccionProveedor.setText("");
        vista.txtTelefonoProveedor.setText("");
        vista.txtCorreoProveedor.setText("");
        vista.txtCodigoProveedor.setText("");
    }
}
