public class Main {

    public static void main(String[] args) {
        // 1. Instanciar 1 ProjectManager, 1 DesarrolladorSenior y 2 DesarrolladorJunior
        ProjectManager pm = new ProjectManager("Laura Gómez", 40.0, true, 12.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("Carlos Ruiz", 32.0, true, 8.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("Sofía Martín", 18.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("Diego Pérez", 18.0, true, "Elena Navarro");

        // 2. Crear 2 instancias de ProyectoSoftware ("Proyecto Alfa" y "Proyecto Beta")
        ProyectoSoftware proyectoAlfa = new ProyectoSoftware("Proyecto Alfa", "TecnoSur", 5000.0, pm);
        ProyectoSoftware proyectoBeta = new ProyectoSoftware("Proyecto Beta", "FinanCorp", 3000.0, pm);

        // 3. Asignar el ProjectManager y el DesarrolladorSenior a ambos proyectos
        System.out.println("--- Asignando PM y Senior a Proyecto Alfa y Proyecto Beta ---");
        proyectoAlfa.agreagarEmpleado(pm);
        proyectoAlfa.agreagarEmpleado(senior);
        proyectoBeta.agreagarEmpleado(pm);
        proyectoBeta.agreagarEmpleado(senior);

        // 4. Asignar el primer DesarrolladorJunior al "Proyecto Alfa"
        System.out.println("\n--- Asignando Junior 1 a Proyecto Alfa ---");
        proyectoAlfa.agreagarEmpleado(junior1);
        proyectoAlfa.agreagarEmpleado(junior2);

        // 5. Intento de infracción: asignar el mismo Junior 1 a "Proyecto Beta"
        System.out.println("\n--- Intento de infracción con Junior 1 en Proyecto Beta ---");
        proyectoBeta.agreagarEmpleado(junior1);

        // Tareas y costes de prueba para darle datos a los informes
        Tarea tarea1 = new Tarea("Diseño de base de datos", 10);
        Tarea tarea2 = new Tarea("API de autenticación", 16);
        tarea1.asignarEmpleado(junior1);
        tarea1.imputarHoras(8);
        tarea1.setEstado(EstadoTarea.FINALIZADA);
        tarea2.asignarEmpleado(senior);
        tarea2.imputarHoras(10);
        proyectoAlfa.agreagarTarea(tarea1);
        proyectoAlfa.agreagarTarea(tarea2);

        // 6. Invocar generarInforme() en ambos proyectos
        System.out.println("\n--- Informe Proyecto Alfa ---");
        proyectoAlfa.generarInforme();

        System.out.println("\n--- Informe Proyecto Beta ---");
        proyectoBeta.generarInforme();
    }
}
