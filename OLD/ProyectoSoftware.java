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
        if (managerResponsable != null) {
            managerResponsable.agregarProyectoLiderado(this);
        }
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
        if (managerResponsable != null) {
            managerResponsable.agregarProyectoLiderado(this);
        }
    }

    public ArrayList<Empleado> getEquipoTrabajo() {
        return equipoTrabajo;
    }

    public ArrayList<Tarea> getListaTareas() {
        return listaTareas;
    }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp == null) {
            return false;
        }

        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            int proyectosActuales = (junior.getProyectoAsignado() != null) ? 1 : 0;
            if (!junior.puedeAsignarseAProyecto(proyectosActuales)) {
                String actual = (junior.getProyectoAsignado() != null)
                        ? junior.getProyectoAsignado().getNombreProyecto()
                        : "otro proyecto";
                System.out.println("[ALERTA SISTEMA]: El Desarrollador Junior '" + junior.getNombre()
                        + "' ya está asignado/a a '" + actual + "' y NO puede sumarse a un segundo proyecto.");
                return false;
            }
            junior.setProyectoAsignado(this);
            if (!equipoTrabajo.contains(junior)) {
                equipoTrabajo.add(junior);
            }
            return true;
        }

        if (emp instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) emp;
            int proyectosActuales = senior.getListaProyectos().size();
            if (!senior.puedeAsignarseAProyecto(proyectosActuales)) {
                System.out.println("[ALERTA SISTEMA]: El Desarrollador Senior '" + senior.getNombre()
                        + "' no puede asignarse a '" + nombreProyecto + "'.");
                return false;
            }
            senior.agregarProyecto(this);
            if (!equipoTrabajo.contains(senior)) {
                equipoTrabajo.add(senior);
            }
            return true;
        }

        if (emp instanceof ProjectManager) {
            ProjectManager pm = (ProjectManager) emp;
            int proyectosActuales = pm.getListaProyectosLiderados().size();
            if (!pm.puedeAsignarseAProyecto(proyectosActuales)) {
                System.out.println("[ALERTA SISTEMA]: El Project Manager '" + pm.getNombre()
                        + "' no puede asignarse a '" + nombreProyecto + "'.");
                return false;
            }
            this.managerResponsable = pm;
            pm.agregarProyectoLiderado(this);
            return true;
        }

        return false;
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null && !listaTareas.contains(tarea)) {
            listaTareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double total = 0.0;
        for (Tarea t : listaTareas) {
            total += t.calcularCosteTarea();
        }
        return total;
    }

    public int calcularProgreso() {
        if (listaTareas.isEmpty()) {
            return 0;
        }
        int finalizadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == EstadoTarea.FINALIZADA) {
                finalizadas++;
            }
        }
        return (finalizadas * 100) / listaTareas.size();
    }

    public void generarInforme() {
        double costeAcumulado = calcularCosteTotal();
        double margenRestante = presupuestoMaximo - costeAcumulado;

        System.out.println("==========================================");
        System.out.println("PANEL DE CONTROL DE PROYECTO - DEVSTUDIO S.L.");
        System.out.println("PROYECTO: " + nombreProyecto);
        if (managerResponsable != null) {
            System.out.println("MANAGER: " + managerResponsable.getNombre()
                    + " (PM) | Plus Gestión: +" + String.format("%.2f", managerResponsable.getPlusGestion()) + " euros");
        }
        System.out.println("CLIENTE: " + cliente);
        System.out.println("ESTADO: " + calcularProgreso() + "% Completado");
        System.out.println("EQUIPO ASIGNADO:");

        if (managerResponsable != null) {
            System.out.println("  [" + managerResponsable.getIdEmpleado() + "] "
                    + managerResponsable.getNombre() + " (Project Manager) | "
                    + managerResponsable.getTarifaHora() + " euros/h | Proyectos: "
                    + managerResponsable.getListaProyectosLiderados().size());
        }

        for (Empleado emp : equipoTrabajo) {
            if (emp instanceof DesarrolladorSenior) {
                DesarrolladorSenior ds = (DesarrolladorSenior) emp;
                System.out.println("  [" + ds.getIdEmpleado() + "] " + ds.getNombre()
                        + " (Dev Senior) | " + ds.getTarifaHora() + " euros/h | Proyectos: "
                        + ds.getListaProyectos().size());
            } else if (emp instanceof DesarrolladorJunior) {
                DesarrolladorJunior dj = (DesarrolladorJunior) emp;
                System.out.println("  [" + dj.getIdEmpleado() + "] " + dj.getNombre()
                        + " (Dev Junior) | " + dj.getTarifaHora() + " euros/h | Proyectos: 1 (MAX)");
            }
        }

        System.out.println("LISTADO DE TAREAS:");
        for (Tarea t : listaTareas) {
            String icono = switch (t.getEstado()) {
                case FINALIZADA -> "[✔]";
                case EN_PROCESO -> "[~]";
                case PENDIENTE -> "[X]";
            };
            String responsable = (t.getEmpleadoAsignado() != null)
                    ? t.getEmpleadoAsignado().getNombre()
                    : "Sin asignar";
            System.out.println("  " + icono + " " + t.getCodigo() + " | " + t.getDescripcion()
                    + " (Asignado: " + responsable + ") | " + t.getHorasReales() + "h | " + t.getEstado());
        }

        System.out.println("RESUMEN FINANCIERO:");
        System.out.println("  Coste Acumulado: " + String.format("%.2f", costeAcumulado) + " euros");
        System.out.println("  Presupuesto Máx: " + String.format("%.2f", presupuestoMaximo)
                + " euros (Margen restante: " + String.format("%.2f", margenRestante) + " euros)");
        System.out.println("==========================================");
    }
}