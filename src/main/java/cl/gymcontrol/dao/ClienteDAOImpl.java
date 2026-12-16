
package cl.gymcontrol.dao;

import cl.gymcontrol.database.ConexionBD;
import cl.gymcontrol.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

 @Override
 public void insertar(Cliente cliente) throws SQLException {

  String consulta = "INSERT INTO clientes(id, nombre, correo, telefono) "
          + "VALUES (seq_clientes.NEXTVAL, ?, ?, ?)";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setString(1, cliente.getNombre());
   ps.setString(2, cliente.getCorreo());
   ps.setString(3, cliente.getTelefono());

   ps.executeUpdate();
  }
 }

 @Override
 public void actualizar(Cliente cliente) throws SQLException {

  String consulta = "UPDATE clientes "
          + "SET nombre = ?, correo = ?, telefono = ? "
          + "WHERE id = ?";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setString(1, cliente.getNombre());
   ps.setString(2, cliente.getCorreo());
   ps.setString(3, cliente.getTelefono());
   ps.setInt(4, cliente.getId());

   ps.executeUpdate();
  }
 }

 @Override
 public void eliminar(int id) throws SQLException {

  String consulta = "DELETE FROM clientes WHERE id = ?";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setInt(1, id);

   ps.executeUpdate();
  }
 }

 @Override
 public List<Cliente> listar() throws SQLException {

  List<Cliente> clientes = new ArrayList<>();

  String consulta = "SELECT * FROM clientes ORDER BY id";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta);
          ResultSet rs = ps.executeQuery()
  ) {

   while (rs.next()) {

    Cliente cliente = new Cliente(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getString("correo"),
            rs.getString("telefono")
    );

    clientes.add(cliente);
   }
  }

  return clientes;
 }
}



