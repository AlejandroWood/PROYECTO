public class Main {

    public static void main(String[] args) {
        // 1. Crear ProjectManager y DesarrolladorSenior (IDs autoincrementales: EMP-01, EMP-02...)
        ProjectManager pm = new ProjectManager("Laura Gómez", 40.0, true, 12.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("Carlos Ruiz", 32.0, true, 8.0);

        // 2. Crear dos DesarrolladorJunior: uno con tutor DesarrolladorSenior y otro con String
        DesarrolladorJunior junior1 = new DesarrolladorJunior("Sofía Martín", 18.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("Diego Pérez", 18.0, true, "Elena Navarro");

        // 3. Crear dos proyectos de software
        ProyectoSoftware proyecto1 = new ProyectoSoftware("Gestor de Inventario", "TecnoSur", 5000.0, pm);
        ProyectoSoftware proyecto2 = new ProyectoSoftware("Portal Clientes", "FinanCorp", 3000.0, pm);

        // Registrar proyecto liderado en el PM
        pm.aprobarProyectoLiderado(proyecto1);

        // 4. Asignar empleados al proyecto1
        System.out.println("--- Asignaciones a Proyecto 1 ---");
        proyecto1.agreagarEmpleado(junior1); // Debe funcionar (0 proyectos previos)
        proyecto1.agreagarEmpleado(junior2); // Debe funcionar (0 proyectos previos)
        proyecto1.agreagarEmpleado(senior);  // Debe funcionar

        // Intentar asignar a junior1 a un segundo proyecto sin desvincularlo (debe rechazarse)
        System.out.println("\n--- Intento de asignar Junior 1 a Proyecto 2 ---");
        proyecto2.agreagarEmpleado(junior1);

        // Asignar al senior al proyecto2 (sí puede por asignación múltiple)
        System.out.println("\n--- Asignación de Senior a Proyecto 2 ---");
        proyecto2.agreagarEmpleado(senior);

        // 5. Crear tareas, asignar empleados, imputar horas y finalizar una
        Tarea tarea1 = new Tarea("Diseño de base de datos", 10);
        Tarea tarea2 = new Tarea("API de autenticación", 16);

        tarea1.asignarEmpleado(junior1); // Tarifa 18.0/h
        tarea1.imputarHoras(8);
        tarea1.setEstado(EstadoTarea.FINALIZADA);

        tarea2.asignarEmpleado(senior);  // Tarifa 32.0 + 8.0 = 40.0/h (polimorfismo)
        tarea2.imputarHoras(10);

        proyecto1.agreagarTarea(tarea1);
        proyecto1.agreagarTarea(tarea2);

        // 6. Comprobar fichas, costes, progreso, presupuesto y riesgo
        System.out.println("\n--- Fichas de empleados ---");
        pm.mostrarFicha();
        senior.mostrarFicha();
        junior1.mostrarFicha();
        junior2.mostrarFicha();

        System.out.println("\n--- Estado y gestión de Proyecto 1 ---");
        proyecto1.generarInforme();
        System.out.println("¿Presupuesto aprobado?: " + pm.aprobarPresupuesto(proyecto1));
        System.out.println("Nivel de riesgo: " + pm.evaluarRiesgoProyecto(proyecto1));
    }
}