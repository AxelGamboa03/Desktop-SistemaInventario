package Procesos;

import DAO.DAOClienteImpl;
import Modelo.Cliente;
import Vista.FormPrincipal;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class ProcesoCliente {

    static DAOClienteImpl daoCliente = new DAOClienteImpl();

    public static void guardarCLiente(FormPrincipal vista, Cliente cliente) throws Exception {
        if (vista.txtNombreCliente.getText().isEmpty() || vista.txtApellidoCliente.getText().isEmpty() || vista.txtDniCliente.getText().isEmpty()
                || vista.txtTelefonoCliente.getText().isEmpty() || vista.txtDireccionCliente.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        List<Cliente> lista = daoCliente.listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getDni().equalsIgnoreCase(vista.txtDniCliente.getText())) {
                JOptionPane.showMessageDialog(vista, "No pueden ver 2 DNI iguales");
                return;
            }
        }
        cliente.setNombre(vista.txtNombreCliente.getText());
        cliente.setApellido(vista.txtApellidoCliente.getText());
        cliente.setDni(vista.txtDniCliente.getText());
        cliente.setTelefono(vista.txtTelefonoCliente.getText());
        cliente.setDireccion(vista.txtDireccionCliente.getText());
        daoCliente.registrar(cliente);
        mostrarTablaCLiente(vista);
        limpiar(vista);
    }

    public static void actualizarCliente(FormPrincipal vista, Cliente cliente) throws Exception {
        if ("".equals(vista.txtDniCliente.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }
        if (vista.txtNombreCliente.getText().isEmpty() || vista.txtApellidoCliente.getText().isEmpty() || vista.txtDniCliente.getText().isEmpty()
                || vista.txtTelefonoCliente.getText().isEmpty() || vista.txtDireccionCliente.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Algun campo esta vacio");
            return;
        }
        cliente.setNombre(vista.txtNombreCliente.getText());
        cliente.setDni(vista.txtDniCliente.getText());
        cliente.setApellido(vista.txtApellidoCliente.getText());
        cliente.setTelefono(vista.txtTelefonoCliente.getText());
        cliente.setDireccion(vista.txtDireccionCliente.getText());
        daoCliente.modificar(cliente);
        mostrarTablaCLiente(vista);
    }

    public static void eliminarCliente(FormPrincipal vista) throws Exception {

        String codigo = vista.txtDniCliente.getText();
        if ("".equals(codigo)) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }
        daoCliente.eliminar(codigo);
        mostrarTablaCLiente(vista);
        limpiar(vista);
    }

    public static void buscarCliente(FormPrincipal vista, Cliente cliente) throws Exception {
        if ("".equals(vista.txtDniCliente.getText())) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el campo DNI");
            return;
        }
        cliente = daoCliente.buscarCodigo(vista.txtDniCliente.getText());
        vista.txtNombreCliente.setText(cliente.getNombre());
        vista.txtApellidoCliente.setText(cliente.getApellido());
        vista.txtDniCliente.setText(cliente.getDni());
        vista.txtTelefonoCliente.setText(cliente.getTelefono());
        vista.txtDireccionCliente.setText(cliente.getDireccion());
    }

    public static void presentacion(FormPrincipal vista) throws Exception {
        
        mostrarTablaCLiente(vista);
    }

    public static void limpiar(FormPrincipal vista) {
        vista.txtNombreCliente.setText("");
        vista.txtApellidoCliente.setText("");
        vista.txtDniCliente.setText("");
        vista.txtTelefonoCliente.setText("");
        vista.txtDireccionCliente.setText("");
        vista.txtNombreCliente.requestFocus();
    }

    public static void mostrarTablaCLiente(FormPrincipal vista) throws Exception {
        List<Cliente> lista = daoCliente.listar();
        DefaultTableModel modelo = (DefaultTableModel) vista.tblTablaCliente.getModel();
        modelo.setRowCount(0);
        Object[] obj = new Object[6];
        for (int i = 0; i < lista.size(); i++) {
            obj[0] = lista.get(i).getId_cliente();
            obj[1] = lista.get(i).getNombre();
            obj[2] = lista.get(i).getApellido();
            obj[3] = lista.get(i).getDni();
            obj[4] = lista.get(i).getTelefono();
            obj[5] = lista.get(i).getDireccion();
            modelo.addRow(obj);
        }
        vista.tblTablaCliente.setModel(modelo);
    }

}
