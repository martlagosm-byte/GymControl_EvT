
package cl.gymcontrol.repository;

import cl.gymcontrol.dao.ClienteDAO;
import cl.gymcontrol.dao.ClienteDAOImpl;
import cl.gymcontrol.dao.MembresiaDAO;
import cl.gymcontrol.dao.MembresiaDAOImpl;

import cl.gymcontrol.model.Cliente;
import cl.gymcontrol.model.Membresia;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class GimnasioRepository {

 private final ClienteDAO clientes = new ClienteDAOImpl();

 private final MembresiaDAO membresias = new MembresiaDAOImpl();

 // Guardar cliente: insertar o actualizar
 public void guardarCliente(Cliente cliente) throws SQLException {

  if (cliente.getNombre() == null || cliente.getNombre().isBlank()
          || cliente.getCorreo() == null || cliente.getCorreo().isBlank()
          || cliente.getTelefono() == null || cliente.getTelefono().isBlank()) {

   throw new IllegalArgumentException(
           "Completa todos los campos."
   );
  }

  try {
   if (cliente.getId() == 0) {
    clientes.insertar(cliente);
   } else {
    clientes.actualizar(cliente);
   }
  } catch (SQLIntegrityConstraintViolationException e) {
   throw new IllegalArgumentException(
           "Ya existe un cliente con ese correo."
   );
  }
 }

 // Listar clientes
 public List<Cliente> listarClientes() throws SQLException {

  return clientes.listar();
 }

 // Eliminar cliente
 public void eliminarCliente(int id) throws SQLException {

  if (membresias.contarPorCliente(id) > 0) {

   throw new IllegalArgumentException(
           "No se puede eliminar: el cliente tiene membresías asociadas."
   );
  }

  clientes.eliminar(id);
 }

 // Listar membresías
 public List<Membresia> listarMembresias() throws SQLException {

  return membresias.listar();
 }

 // Crear membresía
 public void crearMembresia(Membresia membresia) throws SQLException {

  if (membresias.contarPorCliente(membresia.getClienteId()) >= 3) {

   throw new IllegalArgumentException(
           "Un cliente no puede tener más de 3 membresías."
   );
  }

  int maximo = switch (membresia.getTipo()) {

   case "BASICA" -> 10;

   case "PREMIUM" -> 8;

   default -> 5;
  };

  if (membresias.contarPorTipo(membresia.getTipo()) >= maximo) {

   throw new IllegalArgumentException(
           "Se alcanzó el cupo máximo de "
                   + membresia.getTipo() + "."
   );
  }

  membresias.insertar(membresia);
 }

 // Actualizar membresía
 public void actualizarMembresia(Membresia membresia)
         throws SQLException {

  membresias.actualizar(membresia);
 }

 // Eliminar membresía
 public void eliminarMembresia(int id) throws SQLException {

  membresias.eliminar(id);
 }

 // Generar siguiente código
 public String siguienteCodigo() throws SQLException {

  return membresias.siguienteCodigo();
 }
}


