package DAO;

import Modelo.Cliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOClienteImpl extends CConexion implements ICRUD<Cliente> {
    
    @Override
    public void registrar(Cliente t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_registrar_cliente(?,?,?,?,?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getApellido());
            ps.setString(3, t.getDni());
            ps.setString(4, t.getTelefono());
            ps.setString(5, t.getDireccion());
            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }
    
    @Override
    public void modificar(Cliente t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_modificar_cliente(?,?,?,?,?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getApellido());
            ps.setString(3, t.getTelefono());
            ps.setString(4, t.getDireccion());
            ps.setString(5, t.getDni());
            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }
    
    @Override
    public void eliminar(String codigo) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_eliminar_cliente(?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }
    
    @Override
    public List<Cliente> listar() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        try {
            this.Conectar();
            String sql = "SELECT * FROM cliente ORDER BY id_cliente";
            Statement stmt = conectar.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId_cliente(rs.getInt("id_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setDni(rs.getString("dni"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                lista.add(cliente);
            }
            rs.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return lista;
    }
    
    @Override
    public Cliente buscarCodigo(String codigo) throws Exception {
        Cliente cliente = null;
        try {
            this.Conectar();
            String sql = "SELECT * FROM cliente WHERE dni = ? LIMIT 1";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId_cliente(rs.getInt("id_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setDni(rs.getString("dni"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
            }
            rs.close();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return cliente;
    }
}
