package cl.gymcontrol.model;
import java.time.LocalDate;
public class MembresiaBasica extends Membresia {
 public MembresiaBasica(int id,String codigo,int clienteId,Estado estado,LocalDate inicio,LocalDate fin,double precio){super(id,codigo,clienteId,estado,inicio,fin,precio);}
 public String getTipo(){return "BASICA";} public double calcularPrecio(){return precio;}
}
