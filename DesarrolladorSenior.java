import java.util.ArrayList;
import java.util.List;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) {
        super(nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public ArrayList<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(ArrayList<ProyectoSoftware> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        if (proyecto != null && !listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        List<String> nombres = new ArrayList<>();
        for (ProyectoSoftware p : listaProyectos) {
            nombres.add(p.getNombreProyecto());
        }
        System.out.println("[" + idEmpleado + "] " + nombre + " (Senior) | " + tarifaHora
                + " euros/h + " + plusEspecialidad + " euros plus | Proyectos (" + listaProyectos.size() + "): " + nombres);
    }
}