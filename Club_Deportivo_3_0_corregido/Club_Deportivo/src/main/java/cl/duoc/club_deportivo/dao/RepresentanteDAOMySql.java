package cl.duoc.club_deportivo.dao;

import cl.duoc.club_deportivo.database.ConexionBD;
import cl.duoc.club_deportivo.model.Representante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RepresentanteDAOMySql implements RepresentanteDAO
{
    @Override
    public List<Representante> obtenerTodos() throws PersistenciaException
    {
        String sql = "SELECT id, rut, nombre_completo, telefono FROM representante ORDER BY id";
        List<Representante> representantes = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                representantes.add(new Representante(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")));
            }
            return representantes;
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener la lista de representantes desde la base de datos.", e);
        }
    }

    @Override
    public void insertar(Representante representante) throws PersistenciaException
    {
        String sql = "INSERT INTO representante (rut, nombre_completo, telefono) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, representante.getRut());
            ps.setString(2, representante.getNombre());
            ps.setString(3, representante.getTelefono());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    representante.setId(keys.getInt(1));
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("Ya existe un representante con el RUT " + representante.getRut() + ".", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar al representante en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Representante representante) throws PersistenciaException
    {
        String sql = "UPDATE representante SET rut = ?, nombre_completo = ?, telefono = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, representante.getRut());
            ps.setString(2, representante.getNombre());
            ps.setString(3, representante.getTelefono());
            ps.setInt(4, representante.getId());
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No existe un representante con ID " + representante.getId() + ".");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("Ya existe otro representante con el RUT " + representante.getRut() + ".", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar los datos del representante.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException
    {
        String sql = "DELETE FROM representante WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("No se puede eliminar: el representante tiene jugadores asociados.", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar al representante.", e);
        }
    }
}
