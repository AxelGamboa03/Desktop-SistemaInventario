package DAO;

import Modelo.Articulo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;

public class DAOArticuloImpl extends CConexion implements ICRUD<Articulo> {

    @Override
    public void registrar(Articulo t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_registrar_articulo(?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getCodigo());
            ps.setString(2, t.getNombre());
            ps.setDouble(3, t.getPrecio());
            ps.setInt(4, t.getStock());
            ps.setString(5, t.getCategoria());
            ps.setString(6, t.getNombreProveedor());
            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(Articulo t) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_modificar_articulo(?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, t.getCodigo());
            ps.setString(2, t.getNombre());
            ps.setDouble(3, t.getPrecio());
            ps.setInt(4, t.getStock());
            ps.setString(5, t.getCategoria());
            ps.setString(6, t.getNombreProveedor());

            ps.executeUpdate();
            ps.close();
        } catch (ClassNotFoundException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void eliminar(String codigo) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_eliminar_articulo(?)";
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
    public List<Articulo> listar() throws Exception {
        List<Articulo> lista = new ArrayList<>();
        try {
            this.Conectar();
            String sql = "SELECT * FROM vista_articulo ORDER BY codigo";
            Statement stmt = conectar.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Articulo articulo = new Articulo();
                articulo.setId_articulo(rs.getInt("id_articulo"));
                articulo.setCodigo(rs.getString("codigo"));
                articulo.setNombre(rs.getString("nombre"));
                articulo.setPrecio(rs.getDouble("precio"));
                articulo.setStock(rs.getInt("stock"));
                articulo.setCategoria(rs.getString("categoria"));
                articulo.setNombreProveedor(rs.getString("proveedor"));
                lista.add(articulo);
            }
        } catch (ClassNotFoundException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return lista;
    }

    @Override
    public Articulo buscarCodigo(String codigo) throws Exception {
        Articulo articulo = null;
        try {
            this.Conectar();
            String sql = "SELECT * FROM vista_articulo WHERE codigo = ? LIMIT 1";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                articulo = new Articulo();
                articulo.setId_articulo(rs.getInt("id_articulo"));
                articulo.setCodigo(rs.getString("codigo"));
                articulo.setNombre(rs.getString("nombre"));
                articulo.setPrecio(rs.getDouble("precio"));
                articulo.setStock(rs.getInt("stock"));
                articulo.setCategoria(rs.getString("categoria"));
                articulo.setNombreProveedor(rs.getString("proveedor"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return articulo;
    }

    public void agregarProveedor(JComboBox<String> combo) throws Exception {
        try {
            this.Conectar();
            String sql = "SELECT nombre FROM proveedor";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                combo.addItem(rs.getString("nombre"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    public void agregarCategoria(JComboBox<String> combo) throws Exception {
        try {
            this.Conectar();
            String sql = "SELECT nombre FROM categoria";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                combo.addItem(rs.getString("nombre"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

}
