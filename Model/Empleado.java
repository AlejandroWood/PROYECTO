public abstract class Empleado {

    private static int contadorEmpleados = 0;

    protected String idEmpleado;

    protected String nombre;

    protected double tarifaHora;

    protected boolean disponible;

    public Empleado(String nombre, double tarifaHora, boolean disponible) {
        contadorEmpleados++;
        this.idEmpleado = String.format("EMP-%02d", contadorEmpleados);
        this.nombre = nombre;
        this.tarifaHora = tarifaHora;
        this.disponible = disponible;
    }

    public double calcularCosteJornada(int horas) {
        return horas * this.tarifaHora;
    }

    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
