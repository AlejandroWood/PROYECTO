public class DesarrolladorJunior extends Empleado {

    public Object tutorAsignado;

    public ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String nombre, double tarifaHora, boolean disponible, Object tutorAsignado) {
        super(nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    public DesarrolladorJunior(String nombre, double tarifaHora, boolean disponible, String tutorAsignado) {
        super(nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== FICHA DESARROLLADOR JUNIOR ===");
        System.out.println("ID: " + this.idEmpleado);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tarifa base/hora: " + this.tarifaHora);
        System.out.println("Disponible: " + this.disponible);
        System.out.println("Tutor asignado: " + obtenerDescripcionTutor());
        System.out.println("Proyecto asignado: " + (this.proyectoAsignado != null ? this.proyectoAsignado.getNombreProyecto() : "Ninguno"));
    }

    private String obtenerDescripcionTutor() {
        if (this.tutorAsignado == null) {
            return "Sin asignar";
        }
        if (this.tutorAsignado instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) this.tutorAsignado;
            return senior.getNombre() + " (" + senior.getIdEmpleado() + ")";
        }
        return this.tutorAsignado.toString();
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return this.disponible && this.proyectoAsignado == null && proyectosActuales < 1;
    }

    public Object getTutorAsignado() {
        return tutorAsignado;
    }

    public void setTutorAsignado(Object tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) {
        this.proyectoAsignado = proyectoAsignado;
    }
}
