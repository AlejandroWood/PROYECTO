public class Main {
    public static void main(String[] args) {
        // 1. Instanciar 1 ProjectManager, 1 DesarrolladorSenior y 2 DesarrolladorJunior
        ProjectManager pm = new ProjectManager("Laura Méndez", 60.0, true, 300.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("Carlos Ruiz", 48.0, true, 12.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("Ana Gómez", 22.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("Diego Pérez", 20.0, true, "Carlos Ruiz");

        // 2. Crear 2 instancias de ProyectoSoftware ("Proyecto Alfa" y "Proyecto Beta")
        ProyectoSoftware alfa = new ProyectoSoftware("Proyecto Alfa", "Logística Global S.A.", 4500.0, pm);
        ProyectoSoftware beta = new ProyectoSoftware("Proyecto Beta", "Finanzas Ibérica S.L.", 6000.0, pm);

        // 3. Asignar el ProjectManager y el DesarrolladorSenior a ambos proyectos
        alfa.agregarEmpleado(pm);
        beta.agregarEmpleado(pm);
        alfa.agregarEmpleado(senior);
        beta.agregarEmpleado(senior);

        // 4. Asignar el primer DesarrolladorJunior al "Proyecto Alfa"
        alfa.agregarEmpleado(junior1);

        // 5. Intento de infracción: asignar el mismo DesarrolladorJunior al "Proyecto Beta"
        beta.agregarEmpleado(junior1);

        // Tareas de ejemplo para probar costes, progreso e informes
        Tarea t1 = new Tarea("T-101", "Modelo de Datos", 10);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(10);
        t1.setEstado(EstadoTarea.FINALIZADA);

        Tarea t2 = new Tarea("T-102", "API Rest Auth", 15);
        t2.asignarEmpleado(junior1);
        t2.imputarHoras(15);
        t2.setEstado(EstadoTarea.EN_PROCESO);

        Tarea t3 = new Tarea("T-103", "Frontend UI", 12);
        t3.asignarEmpleado(pm);
        t3.setEstado(EstadoTarea.PENDIENTE);

        alfa.agregarTarea(t1);
        alfa.agregarTarea(t2);
        alfa.agregarTarea(t3);

        // 6. Invocar generarInforme() en ambos proyectos
        alfa.generarInforme();
        beta.generarInforme();
        junior2.mostrarFicha();
    }
}