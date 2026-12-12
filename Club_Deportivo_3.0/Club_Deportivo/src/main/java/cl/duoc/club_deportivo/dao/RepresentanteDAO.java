package cl.duoc.club_deportivo.dao;

import cl.duoc.club_deportivo.model.Jugador;
import cl.duoc.club_deportivo.model.Representante;

import java.util.List;

public interface RepresentanteDAO
{
    List<Representante> obtenerTodos() throws PersistenciaException;
    void insertar(Representante representante) throws PersistenciaException;
    void actualizar(Representante representante) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
