package cl.gymcontrol.dao;

import cl.gymcontrol.database.ConexionBD;
import cl.gymcontrol.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class MembresiaDAOImpl implements MembresiaDAO {

 @Override
 public void insertar(Membresia membresia) throws SQLException {

  String consulta = "INSERT INTO membresias "
          + "(id, codigo, cliente_id, tipo, estado, fecha_inicio, fecha_fin, precio) "
          + "VALUES (seq_membresias.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setString(1, membresia.getCodigo());
   ps.setInt(2, membresia.getClienteId());
   ps.setString(3, membresia.getTipo());
   ps.setString(4, membresia.getEstado().name());
   ps.setDate(5, Date.valueOf(membresia.getFechaInicio()));
   ps.setDate(6, Date.valueOf(membresia.getFechaFin()));
   ps.setDouble(7, membresia.getPrecio()); // precio BASE

   ps.executeUpdate();
  }
 }

 @Override
 public void actualizar(Membresia membresia) throws SQLException {

  String consulta = "UPDATE membresias "
          + "SET estado = ?, fecha_fin = ?, precio = ? "
          + "WHERE id = ?";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setString(1, membresia.getEstado().name());
   ps.setDate(2, Date.valueOf(membresia.getFechaFin()));
   ps.setDouble(3, membresia.getPrecio()); // precio BASE
   ps.setInt(4, membresia.getId());

   ps.executeUpdate();
  }
 }

 @Override
 public void eliminar(int id) throws SQLException {

  String consulta = "DELETE FROM membresias WHERE id = ?";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   ps.setInt(1, id);

   ps.executeUpdate();
  }
 }

 @Override
 public List<Membresia> listar() throws SQLException {

  List<Membresia> membresias = new ArrayList<>();

  String consulta = "SELECT * FROM membresias ORDER BY id";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta);
          ResultSet rs = ps.executeQuery()
  ) {

   while (rs.next()) {

    String tipo = rs.getString("tipo");

    int id = rs.getInt("id");
    String codigo = rs.getString("codigo");
    int clienteId = rs.getInt("cliente_id");

    Estado estado = Estado.valueOf(
            rs.getString("estado")
    );

    LocalDate fechaInicio = rs.getDate("fecha_inicio")
            .toLocalDate();

    LocalDate fechaFin = rs.getDate("fecha_fin")
            .toLocalDate();

    double precio = rs.getDouble("precio");

    Membresia membresia = switch (tipo) {

     case "BASICA" ->
             new MembresiaBasica(
                     id,
                     codigo,
                     clienteId,
                     estado,
                     fechaInicio,
                     fechaFin,
                     precio
             );

     case "PREMIUM" ->
             new MembresiaPremium(
                     id,
                     codigo,
                     clienteId,
                     estado,
                     fechaInicio,
                     fechaFin,
                     precio
             );

     default ->
             new MembresiaPersonalizada(
                     id,
                     codigo,
                     clienteId,
                     estado,
                     fechaInicio,
                     fechaFin,
                     precio
             );
    };

    membresias.add(membresia);
   }
  }

  return membresias;
 }

 @Override
 public int contarPorCliente(int clienteId) throws SQLException {

  String consulta = "SELECT COUNT(*) FROM membresias "
          + "WHERE cliente_id = ?";

  return contar(consulta, clienteId);
 }

 @Override
 public int contarPorTipo(String tipo) throws SQLException {

  String consulta = "SELECT COUNT(*) FROM membresias "
          + "WHERE tipo = ?";

  return contar(consulta, tipo);
 }

 private int contar(String consulta, Object valor) throws SQLException {

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta)
  ) {

   if (valor instanceof Integer) {
    ps.setInt(1, (Integer) valor);
   } else {
    ps.setString(1, (String) valor);
   }

   try (ResultSet rs = ps.executeQuery()) {

    rs.next();

    return rs.getInt(1);
   }
  }
 }

 @Override
 public String siguienteCodigo() throws SQLException {

  String consulta = "SELECT COALESCE(MAX(TO_NUMBER(SUBSTR(codigo, 5))), 0) + 1 "
          + "FROM membresias";

  try (
          Connection conexion = ConexionBD.obtenerConexion();
          PreparedStatement ps = conexion.prepareStatement(consulta);
          ResultSet rs = ps.executeQuery()
  ) {

   rs.next();

   return String.format(
           "MEM-%04d",
           rs.getInt(1)
   );
  }
 }
}