public class ColaboradorContratado extends Colaborador {
    private static final int DIAS_MES = 30;

    private int diasTrabajadosMes;
    private int sueldoBase;

    public ColaboradorContratado(int id, String nombre, int diasTrabajadosMes, int sueldoBase) {
        super(id, nombre);
        this.diasTrabajadosMes = diasTrabajadosMes;
        this.sueldoBase = sueldoBase;
    }

    @Override
    public int calcularSueldo(){
        int sueldo;
        if(diasTrabajadosMes < DIAS_MES) {
            sueldo = (sueldoBase * diasTrabajadosMes) / DIAS_MES;
        } else {
            sueldo = sueldoBase;
        }
        return sueldo;
    }

    public int getDiasTrabajadosMes() {
        return diasTrabajadosMes;
    }
    public void setDiasTrabajadosMes(int diasTrabajadosMes) {
        this.diasTrabajadosMes = diasTrabajadosMes;
    }
    public int getSueldoBase() {
        return sueldoBase;
    }
    public void setSueldoBase(int sueldoBase) {
        this.sueldoBase = sueldoBase;
    }
}
