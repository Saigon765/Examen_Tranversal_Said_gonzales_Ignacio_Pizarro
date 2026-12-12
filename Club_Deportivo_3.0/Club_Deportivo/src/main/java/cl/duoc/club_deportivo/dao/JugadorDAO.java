package cl.duoc.club_deportivo.dao;

import cl.duoc.club_deportivo.model.Jugador;

import java.util.List;

public interface JugadorDAO
{
    List<Jugador> obtenerTodos() throws PersistenciaException;
    void insertar(Jugador jugador) throws PersistenciaException;
    void actualizar(Jugador jugador) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
