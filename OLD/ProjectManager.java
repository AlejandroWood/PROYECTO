import java.util.ArrayList;
import java.util.List;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String nombre, double tarifaHora, boolean disponible, double plusGestion) {
        super(nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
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

    public void agregarProyectoLiderado(ProyectoSoftware proyecto) {
        if (proyecto != null && !listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    public boolean aprobarPresupuesto(ProyectoSoftware proyecto) {
        if (proyecto == null) {
            return false;
        }
        boolean aprobado = proyecto.calcularCosteTotal() <= proyecto.getPresupuestoMaximo();
        System.out.println("Presupuesto del proyecto '" + proyecto.getNombreProyecto()
                + "' " + (aprobado ? "APROBADO" : "RECHAZADO") + " por " + nombre + ".");
        return aprobado;
    }

    public String evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        if (proyecto == null) {
            return "DESCONOCIDO";
        }
        double coste = proyecto.calcularCosteTotal();
        double presupuesto = proyecto.getPresupuestoMaximo();
        String riesgo;
        if (presupuesto <= 0 || coste > presupuesto) {
            riesgo = "ALTO";
        } else if (coste >= presupuesto * 0.75) {
            riesgo = "MEDIO";
        } else {
            riesgo = "BAJO";
        }
        System.out.println("Riesgo evaluado para '" + proyecto.getNombreProyecto() + "': " + riesgo);
        return riesgo;
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusGestion);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        List<String> nombres = new ArrayList<>();
        for (ProyectoSoftware p : listaProyectosLiderados) {
            nombres.add(p.getNombreProyecto());
        }
        System.out.println("[" + idEmpleado + "] " + nombre + " (PM) | " + tarifaHora
                + " euros/h + " + plusGestion + " euros gestión | Proyectos liderados ("
                + listaProyectosLiderados.size() + "): " + nombres);
    }
}