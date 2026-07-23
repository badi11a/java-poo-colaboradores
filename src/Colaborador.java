public abstract class Colaborador implements IRemunerable {
    private int id;
    private String nombre;

    protected abstract int calcularSueldo();

    public Colaborador(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public int calcularRemuneracion() {
        return calcularSueldo();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
