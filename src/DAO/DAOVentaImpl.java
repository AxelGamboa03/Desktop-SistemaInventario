package DAO;

import Modelo.DetalleVenta;
import Modelo.Venta;
import com.mysql.cj.jdbc.CallableStatement;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;

public class DAOVentaImpl extends CConexion {

    public int registrar(Venta venta) throws Exception {
        int idGenerado = -1;
        try {
            this.Conectar();
            String sql = "CALL sp_registrar_venta(?, ?, ?, ?, ?)";
            CallableStatement cs = (CallableStatement) conectar.prepareCall(sql);
            cs.setString(1, venta.getNombrecliente());
            cs.setString(2, venta.getMetodoPago());
            cs.setDate(3, new Date(venta.getFecha().getTime()));
            cs.setDouble(4, venta.getTotal_venta());
            cs.registerOutParameter(5, java.sql.Types.INTEGER);
            cs.executeUpdate();
            idGenerado = cs.getInt(5);
            cs.close();
        } catch (Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return idGenerado;
    }

    public void registrarDetalleVenta(List<DetalleVenta> detalles) throws Exception {
        try {
            this.Conectar();
            String sql = "CALL sp_registrar_detalle_venta(?, ?, ?, ?)";
            PreparedStatement ps = conectar.prepareStatement(sql);

            for (DetalleVenta d : detalles) {
                ps.setInt(1, d.getId_venta());
                ps.setString(2, d.getCodigoArticulo());
                ps.setInt(3, d.getCantidad());
                ps.setDouble(4, d.getPrecio_unitario());
                ps.addBatch();
            }
            ps.executeBatch();
            ps.close();
        } catch (Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    public void agregarMetodoPago(JComboBox<String> combo) throws Exception {
        try {
            this.Conectar();
            String sql = "SELECT tipo_pago FROM metodo_pago";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                combo.addItem(rs.getString("tipo_pago"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    public List<Venta> listar() throws Exception {
        List<Venta> lista = new ArrayList<>();
        try {
            this.Conectar();
            String sql = "SELECT * FROM vista_venta ORDER BY id_venta";
            Statement stmt = conectar.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Venta venta = new Venta();
                venta.setId_venta(rs.getInt("id_venta"));
                venta.setNombrecliente(rs.getString("nombre_cliente"));
                venta.setMetodoPago(rs.getString("tipo_metodo"));
                venta.setFecha(rs.getDate("fecha"));
                venta.setTotal_venta(rs.getDouble("total_venta"));
                lista.add(venta);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return lista;
    }

}
