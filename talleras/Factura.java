

public class Factura
{
   
    private int numeroFactura;
    private Cliente cliente;
    private Pago pago;
    private String estado;

    public Factura(int numeroFactura, Cliente cliente, Pago pago)
    {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.pago = pago;
        this.estado = "pendiente";
    }

    public void generarFactura()
    {
        System.out.println("---- FACTURA #" + numeroFactura + " ----");
        System.out.println("Cliente: " + cliente.getNombre());
        pago.InfoPago();
        System.out.println("Estado: " + estado);
    }

    public void marcarComoPagada()
    {
        pago.procesarPago();
        estado = "pagada";
    }

    public String getEstado() { return estado; }
    public int getNumeroFactura() { return numeroFactura; }
}