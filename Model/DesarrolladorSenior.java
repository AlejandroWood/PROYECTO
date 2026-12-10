import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {

    public double plusEspecialidad;

    public ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) {
        super(nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (this.tarifaHora + this.plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return this.disponible;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== FICHA DESARROLLADOR SENIOR ===");
        System.out.println("ID: " + this.idEmpleado);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tarifa base/hora: " + this.tarifaHora);
        System.out.println("Plus especialidad: " + this.plusEspecialidad);
        System.out.println("Disponible: " + this.disponible);
        System.out.println("Proyectos asignados: " + this.listaProyectos.size());
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        if (proyecto != null && !this.listaProyectos.contains(proyecto)) {
            this.listaProyectos.add(proyecto);
        }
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
}
