package cl.gymcontrol.dao;

import cl.gymcontrol.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    void insertar(Cliente cliente) throws SQLException;

    void actualizar(Cliente cliente) throws SQLException;

    void eliminar(int id) throws SQLException;

    List<Cliente> listar() throws SQLException;
}

