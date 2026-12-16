package cl.gymcontrol.model;
import java.time.LocalDate;
public class MembresiaPersonalizada extends Membresia {
 public MembresiaPersonalizada(int id,String codigo,int clienteId,Estado estado,LocalDate inicio,LocalDate fin,double precio){super(id,codigo,clienteId,estado,inicio,fin,precio);}
 public String getTipo(){return "PERSONALIZADA";} public double calcularPrecio(){return precio*1.5;}
}
