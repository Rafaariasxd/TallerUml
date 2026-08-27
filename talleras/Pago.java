
/**
 * Write a description of class Pago here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pago
{
    private String TipoPago;
    private double monto;
    private String Fecha;
    private boolean pagado;

    public Pago(String TipoPago, double monto, String Fecha)
    {
        this.TipoPago = TipoPago;
        this.monto = monto;
        this.Fecha = Fecha;
        this.pagado = false;

    }
    public void procesarPago(){
        if (TipoPago.equals("efectivo")){
            System.out.println("procesando pago en efectivo por $ " + monto);
            pagado = true;
        }
        else if (TipoPago.equals("Tarjeta")){
            System.out.println("procesando pago por tarjeta por $ " + monto);
            pagado = true;

        }
        else if (TipoPago.equals("transferencia")){
            System.out.println("procesando pago por transferencia por $ " +monto);
            pagado = true;
        }

            else    {
                System.out.println("tipo de pago no reconocido");
            }

        }

    
    
    
    
    public void InfoPago()
    {
        System.out.println("tipo: " + TipoPago + " | Monto: $" + monto + " | Fecha: " + Fecha + " | Pagado: " + pagado);
            
    }
    
    public String getTipoPago() { return TipoPago;}
    public double getMonto(){ return monto;}
    public String getFecha(){ return Fecha;}
    public boolean isPagado(){return pagado;}
    
    public void setTipoPago(String TipoPago){this.TipoPago = TipoPago;}
    public void setMonto(double monto){this.monto = monto;}
}