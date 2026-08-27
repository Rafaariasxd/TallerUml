
/**
 * Write a description of class Cliente here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cliente
{
       private String nombre;
       private int idCliente;
       
       public Cliente(String nombre, int idCliente)
       {
            this.nombre = nombre;
            this.idCliente = idCliente;
            
        }
        
       public void realizarPago(Pago P)
       {
            System.out.println(nombre + "esta realizando un pago...");
            p.procesarPago();
        
        }
        
       public String getNombre(){return nombre;}
       public int getidCliente(){return idCliente;}
       
   
}