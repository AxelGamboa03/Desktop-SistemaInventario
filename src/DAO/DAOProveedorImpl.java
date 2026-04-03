package DAO;

import Modelo.Proveedor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOProveedorImpl extends CConexion implements ICRUD<Proveedor> {

    @Override
    public void registrar(Proveedor t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_registrar_proveedor(?,?,?,?,?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getDireccion());
            ps.setString(3, t.getTelefono());
            ps.setString(4, t.getCorreo());
            ps.setString(5, t.getCodigo());
            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(Proveedor t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_modificar_proveedor(?,?,?,?,?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getDireccion());
            ps.setString(3, t.getTelefono());
            ps.setString(4, t.getCorreo());
            ps.setString(5, t.getCodigo());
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
            String sql = "CALL sp_eliminar_proveedor(?)";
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
    public List<Proveedor> listar() throws Exception {
        List<Proveedor> lista = new ArrayList<>();
        try {
            this.Conectar();
            String sql = "SELECT * FROM proveedor ORDER BY id_proveedor";
            Statement stmt = conectar.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Proveedor proveedor = new Proveedor();
                proveedor.setId_proveedor(rs.getInt("id_proveedor"));
                proveedor.setCodigo(rs.getString("codigo"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setDireccion(rs.getString("direccion"));
                proveedor.setTelefono(rs.getString("telefono"));
                proveedor.setCorreo(rs.getString("correo"));
                lista.add(proveedor);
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
    public Proveedor buscarCodigo(String codigo) throws Exception {
        Proveedor proveedor = null;
        try {
            this.Conectar();
            String sql = "SELECT * FROM proveedor WHERE codigo = ? LIMIT 1";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                proveedor = new Proveedor();
                proveedor.setId_proveedor(rs.getInt("id_proveedor"));
                proveedor.setCodigo(rs.getString("codigo"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setDireccion(rs.getString("direccion"));
                proveedor.setTelefono(rs.getString("telefono"));
                proveedor.setCorreo(rs.getString("correo"));
            }
            rs.close();
            ps.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return proveedor;
    }
}
