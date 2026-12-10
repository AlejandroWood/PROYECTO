import java.util.ArrayList;

public class ProjectManager extends Empleado {

    public double plusGestion;

    public ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager() {
        super("", 0.0d, true);
        this.plusGestion = 0.0d;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    public ProjectManager(String nombre, double tarifaHora, boolean disponible, double plusGestion) {
        super(nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (this.tarifaHora + this.plusGestion);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return this.disponible;
    }

    public boolean aprobarPresupuesto(ProyectoSoftware proyecto) {
        if (proyecto == null) {
            return false;
        }
        return proyecto.calcularCosteTotal() <= proyecto.getPresupuestoMaximo();
    }

    public String evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        if (proyecto == null) {
            return "DESCONOCIDO";
        }
        double costeActual = proyecto.calcularCosteTotal();
        double presupuesto = proyecto.getPresupuestoMaximo();
        double progreso = proyecto.calcularProgreso();

        if (presupuesto > 0 && costeActual > presupuesto) {
            return "ALTO";
        }
        if ((presupuesto > 0 && costeActual >= presupuesto * 0.8) || (progreso < 50.0 && costeActual > 0)) {
            return "MEDIO";
        }
        return "BAJO";
    }

    public void aprobarProyectoLiderado(ProyectoSoftware proyecto) {
        if (proyecto != null && !this.listaProyectosLiderados.contains(proyecto)) {
            this.listaProyectosLiderados.add(proyecto);
        }
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== FICHA PROJECT MANAGER ===");
        System.out.println("ID: " + this.idEmpleado);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tarifa base/hora: " + this.tarifaHora);
        System.out.println("Plus gestión: " + this.plusGestion);
        System.out.println("Disponible: " + this.disponible);
        System.out.println("Proyectos liderados: " + this.listaProyectosLiderados.size());
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion;
    }

    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }

    public void setListaProyectosLiderados(ArrayList<ProyectoSoftware> listaProyectosLiderados) {
        this.listaProyectosLiderados = listaProyectosLiderados;
    }
}
