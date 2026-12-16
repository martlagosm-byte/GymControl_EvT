package cl.gymcontrol.dao;

import cl.gymcontrol.model.Membresia;

import java.sql.SQLException;
import java.util.List;

public interface MembresiaDAO {

    void insertar(Membresia membresia) throws SQLException;

    void actualizar(Membresia membresia) throws SQLException;

    void eliminar(int id) throws SQLException;

    List<Membresia> listar() throws SQLException;

    int contarPorCliente(int clienteId) throws SQLException;

    int contarPorTipo(String tipo) throws SQLException;

    String siguienteCodigo() throws SQLException;
}