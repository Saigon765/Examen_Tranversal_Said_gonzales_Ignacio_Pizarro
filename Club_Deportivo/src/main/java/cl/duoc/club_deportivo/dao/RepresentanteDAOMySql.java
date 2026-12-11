package cl.duoc.club_deportivo.dao;


import cl.duoc.club_deportivo.database.ConexionBD;
import cl.duoc.club_deportivo.model.Representante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepresentanteDAOMySql implements RepresentanteDAO
{
    @Override
    public List<Representante> obtenerTodos()
    {
        String sql = "SELECT id,rut,nombre_completo,telefono FROM representante";
        List<Representante> representantes = new ArrayList<>();
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next())
            {
                representantes.add(new Representante(rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getInt("telefono")));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return representantes;
    }
    @Override
    public void insertar(Representante representante)
    {
        String sql = "INSERT INTO representante(rut,nombre_completo,telefono) VALUES (?,?,?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, representante.getRut());
            ps.setString(2,representante.getNombre());
            ps.setInt(3,representante.getTelefono());
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    @Override
    public void actualizar(Representante representante)
    {
        String sql = "UPDATE representante SET rut = ?, nombre_completo = ?, telefono = ?";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, representante.getRut());
            ps.setString(2,representante.getNombre());
            ps.setInt(3,representante.getTelefono());
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    @Override
    public void eliminar(int id)
    {
        String sql = "";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1,id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
