package DAO;

import Modelo.Usuario;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DAOUsuarioImpl extends CConexion {

    public boolean validarUsuario(Usuario us) throws Exception{
        try {
            this.Conectar();
            String sql = "CALL sp_validar_usuario(?, ?)";
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, us.getNombre_usuario());
            ps.setString(2, us.getContrasenia());
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }catch(ClassNotFoundException | SQLException e){
            throw e;
        } finally {
            this.Cerrar();
        }

    }
}
