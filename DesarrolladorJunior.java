public class DesarrolladorJunior extends Empleado {
    private Object tutorAsignado; // Puede ser un DesarrolladorSenior o un String
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String nombre, double tarifaHora, boolean disponible, Object tutorAsignado) {
        super(nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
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

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible && proyectosActuales < 1 && this.proyectoAsignado == null;
    }

    @Override
    public void mostrarFicha() {
        String nombreTutor;
        if (tutorAsignado instanceof DesarrolladorSenior) {
            nombreTutor = ((DesarrolladorSenior) tutorAsignado).getNombre();
        } else if (tutorAsignado != null) {
            nombreTutor = tutorAsignado.toString();
        } else {
            nombreTutor = "Sin tutor";
        }

        String nombreProyecto = (proyectoAsignado != null)
                ? proyectoAsignado.getNombreProyecto()
                : "Sin proyecto asignado";

        System.out.println("[" + idEmpleado + "] " + nombre + " (Desarrollador Junior)");
        System.out.println("  Tarifa/h: " + tarifaHora + " euros | Disponible: " + disponible);
        System.out.println("  Tutor: " + nombreTutor + " | Proyecto activo: " + nombreProyecto);
    }
}