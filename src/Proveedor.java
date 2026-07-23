public class Proveedor implements IRemunerable {
    private String nombre;
    private int numeroFactura;
    private int valorFactura;

    @Override
    public int calcularRemuneracion() {
        return this.valorFactura;
    }

    public Proveedor(String nombre, int numeroFactura, int valorFactura) {
        this.nombre = nombre;
        this.numeroFactura = numeroFactura;
        this.valorFactura = valorFactura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public int getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(int valorFactura) {
        this.valorFactura = valorFactura;
    }

    
}
