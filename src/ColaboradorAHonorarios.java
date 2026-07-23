public class ColaboradorAHonorarios extends Colaborador {
    private int valorHora;
    private int horasTrabajadasMes;

    public ColaboradorAHonorarios(int id, String nombre, int valorHora, int horasTrabajadasMes) {
        super(id, nombre);
        this.valorHora = valorHora;
        this.horasTrabajadasMes = horasTrabajadasMes;
    }

    @Override
    public int calcularSueldo(){
        int sueldo = 0;
        sueldo = valorHora * horasTrabajadasMes;
        return sueldo;
    }

    public int getValorHora() {
        return valorHora;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadasMes() {
        return horasTrabajadasMes;
    }

    public void setHorasTrabajadasMes(int horasTrabajadasMes) {
        this.horasTrabajadasMes = horasTrabajadasMes;
    }
}
