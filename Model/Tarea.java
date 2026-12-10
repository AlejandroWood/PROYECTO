public class Tarea {

    private static int contadorTareas = 0;

    private String codigo;

    private String descripcion;

    private int horasEstimadas;

    private int horasReales;

    private EstadoTarea estado;

    private Empleado empleadoAsignado;

    public Tarea(String descripcion, int horasEstimadas) {
        contadorTareas++;
        this.codigo = String.format("T-%02d", contadorTareas);
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
        this.empleadoAsignado = null;
    }

    public void imputarHoras(int horas) {
        this.horasReales += horas;
        if (this.estado == EstadoTarea.PENDIENTE) {
            this.estado = EstadoTarea.EN_PROCESO;
        }
    }

    public void asignarEmpleado(Empleado empleado) {
        this.empleadoAsignado = empleado;
    }

    public double calcularCosteTarea() {
        if (this.empleadoAsignado == null) {
            return 0.0d;
        }
        return this.empleadoAsignado.calcularCosteJornada(this.horasReales);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    public int getHorasReales() {
        return horasReales;
    }

    public void setHorasReales(int horasReales) {
        this.horasReales = horasReales;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEmpleadoAsignado(Empleado empleadoAsignado) {
        this.empleadoAsignado = empleadoAsignado;
    }
}
