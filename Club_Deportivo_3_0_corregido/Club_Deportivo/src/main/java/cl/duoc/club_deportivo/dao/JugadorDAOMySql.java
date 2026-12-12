package cl.duoc.club_deportivo.dao;

import cl.duoc.club_deportivo.database.ConexionBD;
import cl.duoc.club_deportivo.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JugadorDAOMySql implements JugadorDAO
{

    private static final int TIPO_ARQUERO = 1;
    private static final int TIPO_JUGADOR_CAMPO = 2;
    private static final int TIPO_DELANTERO = 3;

    @Override
    public List<Jugador> obtenerTodos() throws PersistenciaException {
        String sql = """
                SELECT j.id, j.id_tipo, j.codigo_ficha, j.nombre_completo, j.pais_origen,
                       j.edad, j.pierna_habil, j.sueldo_base, j.bonus_gol, j.bonus_asistencia,
                       j.goles, j.asistencias, j.estado,
                       j.altura_cm, j.tipo_guantes,
                       j.precision_pases, j.rol_tactico,
                       j.velocidad_punta, j.remates_arco,
                       r.id AS rep_id, r.rut AS rep_rut,
                       r.nombre_completo AS rep_nombre, r.telefono AS rep_telefono
                FROM jugador j
                INNER JOIN representante r ON j.id_representante = r.id
                ORDER BY j.id
                """;

        List<Jugador> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(construirJugador(rs));
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener la lista de jugadores desde la base de datos.", e);
        }
    }

    @Override
    public void insertar(Jugador jugador) throws PersistenciaException {
        String sql = """
                INSERT INTO jugador (id_tipo, codigo_ficha, nombre_completo, pais_origen,
                                     edad, pierna_habil, sueldo_base, bonus_gol, bonus_asistencia,
                                     goles, asistencias, estado, id_representante,
                                     altura_cm, tipo_guantes,
                                     precision_pases, rol_tactico,
                                     velocidad_punta, remates_arco)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (jugador instanceof Arquero arquero) {
                ps.setInt(1, TIPO_ARQUERO);
                ps.setString(2, arquero.getCodigoFicha());
                ps.setString(3, arquero.getNombreCompleto());
                ps.setString(4, arquero.getPaisOrigen());
                ps.setInt(5, arquero.getEdad());
                ps.setString(6, arquero.getPiernaHabil());
                ps.setInt(7, arquero.getSueldoBase());
                ps.setInt(8, arquero.getBonusGol());
                ps.setInt(9, arquero.getBonusAsistencia());
                ps.setInt(10, arquero.getGoles());
                ps.setInt(11, arquero.getAsistencias());
                ps.setBoolean(12, arquero.isEstado());
                ps.setInt(13, arquero.getRepresentante().getId());
                ps.setDouble(14, arquero.getAlturaCm());
                ps.setString(15, arquero.getTipoGuantes());
                ps.setNull(16, Types.INTEGER);
                ps.setNull(17, Types.VARCHAR);
                ps.setNull(18, Types.DECIMAL);
                ps.setNull(19, Types.INTEGER);

            } else if (jugador instanceof JugadorCampo campo) {
                ps.setInt(1, TIPO_JUGADOR_CAMPO);
                ps.setString(2, campo.getCodigoFicha());
                ps.setString(3, campo.getNombreCompleto());
                ps.setString(4, campo.getPaisOrigen());
                ps.setInt(5, campo.getEdad());
                ps.setString(6, campo.getPiernaHabil());
                ps.setInt(7, campo.getSueldoBase());
                ps.setInt(8, campo.getBonusGol());
                ps.setInt(9, campo.getBonusAsistencia());
                ps.setInt(10, campo.getGoles());
                ps.setInt(11, campo.getAsistencias());
                ps.setBoolean(12, campo.isEstado());
                ps.setInt(13, campo.getRepresentante().getId());
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
                ps.setInt(16, (int) campo.getPrecisionPases());
                ps.setString(17, campo.getRolTactico());
                ps.setNull(18, Types.DECIMAL);
                ps.setNull(19, Types.INTEGER);

            } else if (jugador instanceof Delantero delantero) {
                ps.setInt(1, TIPO_DELANTERO);
                ps.setString(2, delantero.getCodigoFicha());
                ps.setString(3, delantero.getNombreCompleto());
                ps.setString(4, delantero.getPaisOrigen());
                ps.setInt(5, delantero.getEdad());
                ps.setString(6, delantero.getPiernaHabil());
                ps.setInt(7, delantero.getSueldoBase());
                ps.setInt(8, delantero.getBonusGol());
                ps.setInt(9, delantero.getBonusAsistencia());
                ps.setInt(10, delantero.getGoles());
                ps.setInt(11, delantero.getAsistencias());
                ps.setBoolean(12, delantero.isEstado());
                ps.setInt(13, delantero.getRepresentante().getId());
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.INTEGER);
                ps.setNull(17, Types.VARCHAR);
                ps.setDouble(18, delantero.getVelocidadPunta());
                ps.setInt(19, delantero.getRematesArco());
            }

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    jugador.setId(keys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el identificador generado del jugador.");
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el jugador en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Jugador jugador) throws PersistenciaException {
        String sql = """
                UPDATE jugador
                SET id_tipo = ?, codigo_ficha = ?, nombre_completo = ?, pais_origen = ?,
                    edad = ?, pierna_habil = ?, sueldo_base = ?, bonus_gol = ?, bonus_asistencia = ?,
                    goles = ?, asistencias = ?, estado = ?, id_representante = ?,
                    altura_cm = ?, tipo_guantes = ?,
                    precision_pases = ?, rol_tactico = ?,
                    velocidad_punta = ?, remates_arco = ?
                WHERE id = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (jugador instanceof Arquero arquero) {
                ps.setInt(1, TIPO_ARQUERO);
                ps.setString(2, arquero.getCodigoFicha());
                ps.setString(3, arquero.getNombreCompleto());
                ps.setString(4, arquero.getPaisOrigen());
                ps.setInt(5, arquero.getEdad());
                ps.setString(6, arquero.getPiernaHabil());
                ps.setInt(7, arquero.getSueldoBase());
                ps.setInt(8, arquero.getBonusGol());
                ps.setInt(9, arquero.getBonusAsistencia());
                ps.setInt(10, arquero.getGoles());
                ps.setInt(11, arquero.getAsistencias());
                ps.setBoolean(12, arquero.isEstado());
                ps.setInt(13, arquero.getRepresentante().getId());
                ps.setDouble(14, arquero.getAlturaCm());
                ps.setString(15, arquero.getTipoGuantes());
                ps.setNull(16, Types.INTEGER);
                ps.setNull(17, Types.VARCHAR);
                ps.setNull(18, Types.DECIMAL);
                ps.setNull(19, Types.INTEGER);

            } else if (jugador instanceof JugadorCampo campo) {
                ps.setInt(1, TIPO_JUGADOR_CAMPO);
                ps.setString(2, campo.getCodigoFicha());
                ps.setString(3, campo.getNombreCompleto());
                ps.setString(4, campo.getPaisOrigen());
                ps.setInt(5, campo.getEdad());
                ps.setString(6, campo.getPiernaHabil());
                ps.setInt(7, campo.getSueldoBase());
                ps.setInt(8, campo.getBonusGol());
                ps.setInt(9, campo.getBonusAsistencia());
                ps.setInt(10, campo.getGoles());
                ps.setInt(11, campo.getAsistencias());
                ps.setBoolean(12, campo.isEstado());
                ps.setInt(13, campo.getRepresentante().getId());
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
                ps.setInt(16, (int) campo.getPrecisionPases());
                ps.setString(17, campo.getRolTactico());
                ps.setNull(18, Types.DECIMAL);
                ps.setNull(19, Types.INTEGER);

            } else if (jugador instanceof Delantero delantero) {
                ps.setInt(1, TIPO_DELANTERO);
                ps.setString(2, delantero.getCodigoFicha());
                ps.setString(3, delantero.getNombreCompleto());
                ps.setString(4, delantero.getPaisOrigen());
                ps.setInt(5, delantero.getEdad());
                ps.setString(6, delantero.getPiernaHabil());
                ps.setInt(7, delantero.getSueldoBase());
                ps.setInt(8, delantero.getBonusGol());
                ps.setInt(9, delantero.getBonusAsistencia());
                ps.setInt(10, delantero.getGoles());
                ps.setInt(11, delantero.getAsistencias());
                ps.setBoolean(12, delantero.isEstado());
                ps.setInt(13, delantero.getRepresentante().getId());
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.INTEGER);
                ps.setNull(17, Types.VARCHAR);
                ps.setDouble(18, delantero.getVelocidadPunta());
                ps.setInt(19, delantero.getRematesArco());
            }

            ps.setInt(20, jugador.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar los datos del jugador.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM jugador WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el jugador.", e);
        }
    }

    private Jugador construirJugador(ResultSet rs) throws SQLException {
        Representante representante = new Representante(
                rs.getInt("rep_id"),
                rs.getString("rep_rut"),
                rs.getString("rep_nombre"),
                rs.getString("rep_telefono")
        );

        int id = rs.getInt("id");
        int idTipo = rs.getInt("id_tipo");
        String codigoFicha = rs.getString("codigo_ficha");
        String nombreCompleto = rs.getString("nombre_completo");
        String paisOrigen = rs.getString("pais_origen");
        int edad = rs.getInt("edad");
        String piernaHabil = rs.getString("pierna_habil");
        int sueldoBase = rs.getInt("sueldo_base");
        int bonusGol = rs.getInt("bonus_gol");
        int bonusAsistencia = rs.getInt("bonus_asistencia");
        int goles = rs.getInt("goles");
        int asistencias = rs.getInt("asistencias");
        boolean estado = rs.getBoolean("estado");

        if (idTipo == TIPO_ARQUERO) {
            return new Arquero(
                    id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil,
                    sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado,
                    representante,
                    rs.getInt("altura_cm"),
                    rs.getString("tipo_guantes")
            );
        } else if (idTipo == TIPO_JUGADOR_CAMPO) {
            return new JugadorCampo(
                    id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil,
                    sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado,
                    representante,
                    JugadorCampo.TIPO,
                    rs.getString("rol_tactico"),
                    rs.getInt("precision_pases")
            );
        } else {
            return new Delantero(
                    id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil,
                    sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado,
                    representante,
                    rs.getDouble("velocidad_punta"),
                    rs.getInt("remates_arco")
            );
        }
    }
}
