package cl.gymcontrol.model;
import java.time.LocalDate;
public class MembresiaPremium extends Membresia {
 public MembresiaPremium(int id,String codigo,int clienteId,Estado estado,LocalDate inicio,LocalDate fin,double precio){super(id,codigo,clienteId,estado,inicio,fin,precio);}
 public String getTipo(){return "PREMIUM";} public double calcularPrecio(){return precio*1.25;}
}
