
import java.util.ArrayList;

public class sistemaPagos
{
    private ArrayList<Pago> historialPagos;
    private ArrayList<Factura> facturas;

    public sistemaPagos()
    {
        historialPagos = new ArrayList<>();
        facturas = new ArrayList<>();
    }

    public void registrarPago(Pago p)
    {
        historialPagos.add(p);
    }

    public void registrarFactura(Factura f)
    {
        facturas.add(f);
    }

    public double totalRecaudado()
    {
        double total = 0;
        for (Pago p : historialPagos) {
            if (p.isPagado()) {
                total = total + p.getMonto();
            }
        }
        return total;
    }

    public void listarPagos()
    {
        for (Pago p : historialPagos) {
            p.InfoPago();
        }
    }

    public void listarFacturas()
    {
        for (Factura f : facturas) {
            f.generarFactura();
        }
    }

}