import java.util.ArrayList;

public class ProyectoSoftware {

    private String nombreProyecto;

    private String cliente;

    private double presupuestoMaximo;

    private ProjectManager managerResponsable;

    private ArrayList<Empleado> equipoTrabajo;

    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo, ProjectManager managerResponsable) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;
        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
    }

    public boolean agreagarEmpleado(Empleado empleado) {
        int proyectosActuales = contarProyectosActuales(empleado);
        if (!empleado.puedeAsignarseAProyecto(proyectosActuales)) {
            System.out.println("No se puede asignar a " + empleado.getNombre() + " al proyecto " + this.nombreProyecto + " por restricciones de asignación.");
            return false;
        }

        if (!this.equipoTrabajo.contains(empleado)) {
            this.equipoTrabajo.add(empleado);
        }

        if (empleado instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) empleado;
            junior.setProyectoAsignado(this);
            junior.setDisponible(false);
        } else if (empleado instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) empleado;
            senior.agregarProyecto(this);
        } else if (empleado instanceof ProjectManager) {
            ProjectManager pm = (ProjectManager) empleado;
            pm.aprobarProyectoLiderado(this);
        }

        return true;
    }

    private int contarProyectosActuales(Empleado empleado) {
        if (empleado instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) empleado;
            return (junior.getProyectoAsignado() != null) ? 1 : 0;
        } else if (empleado instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) empleado;
            return senior.getListaProyectos().size();
        } else if (empleado instanceof ProjectManager) {
            ProjectManager pm = (ProjectManager) empleado;
            return pm.getListaProyectosLiderados().size();
        }
        return 0;
    }

    public void agreagarTarea(Tarea tarea) {
        this.listaTareas.add(tarea);
    }

    public double calcularCosteTotal() {
        double total = 0.0d;
        for (Tarea tarea : this.listaTareas) {
            total += tarea.calcularCosteTarea();
        }
        return total;
    }

    public double calcularProgreso() {
        if (this.listaTareas.isEmpty()) {
            return 0.0d;
        }
        int tareasFinalizadas = 0;
        for (Tarea tarea : this.listaTareas) {
            if (tarea.getEstado() == EstadoTarea.FINALIZADA) {
                tareasFinalizadas++;
            }
        }
        return (tareasFinalizadas * 100.0d) / this.listaTareas.size();
    }

    public void generarInforme() {
        System.out.println("=== INFORME DEL PROYECTO ===");
        System.out.println("Proyecto: " + this.nombreProyecto);
        System.out.println("Cliente: " + this.cliente);
        System.out.println("Manager responsable: " + (this.managerResponsable != null ? this.managerResponsable.getNombre() : "Sin asignar"));
        System.out.println("Presupuesto máximo: " + this.presupuestoMaximo);
        System.out.println("Coste actual acumulado: " + calcularCosteTotal());
        System.out.println("Progreso: " + calcularProgreso() + "%");
        System.out.println("Miembros en equipo: " + this.equipoTrabajo.size());
        System.out.println("Total de tareas: " + this.listaTareas.size());
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public void setPresupuestoMaximo(double presupuestoMaximo) {
        this.presupuestoMaximo = presupuestoMaximo;
    }

    public ProjectManager getManagerResponsable() {
        return managerResponsable;
    }

    public void setManagerResponsable(ProjectManager managerResponsable) {
        this.managerResponsable = managerResponsable;
    }

    public ArrayList<Empleado> getEquipoTrabajo() {
        return equipoTrabajo;
    }

    public void setEquipoTrabajo(ArrayList<Empleado> equipoTrabajo) {
        this.equipoTrabajo = equipoTrabajo;
    }

    public ArrayList<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(ArrayList<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }
}
