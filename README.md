# Sistema de Gestión de Proyectos — DevStudio S.L.

Aplicación en Java orientada a objetos para gestionar proyectos de software, equipos de desarrollo, imputación de horas, costes y seguimiento de tareas.

## Descripción general

El sistema modela el funcionamiento interno de la consultora **DevStudio S.L.** mediante:
- **Herencia y polimorfismo:** Jerarquía encabezada por la clase abstracta `Empleado`, con las subclases `DesarrolladorJunior`, `DesarrolladorSenior` y `ProjectManager`.
- **Reglas de negocio:**
  - Generación automática de identificadores para empleados y tareas.
  - Restricción de **un único proyecto activo** para `DesarrolladorJunior` (con soporte de tutor como `DesarrolladorSenior` o `String`).
  - **Asignación múltiple** a proyectos para `DesarrolladorSenior` y `ProjectManager`.
  - Cálculo de costes de jornada y tarea aplicando tarifas base y complementos (`plusEspecialidad` y `plusGestion`).
- **Modelado UML:** Incluye tanto el diseño inicial (ingeniería directa) como el diagrama obtenido a partir del código final (ingeniería inversa).

## Estructura del repositorio

- `src/` — Código fuente en Java (`Empleado`, `DesarrolladorJunior`, `DesarrolladorSenior`, `ProjectManager`, `Tarea`, `ProyectoSoftware`, `EstadoTarea` y `Main`).
- `uml/` — Diagramas de clases (diseño inicial e ingeniería inversa).
- `README.md` — Documentación general y guía de ejecución.

## Requisitos y ejecución

Necesitarás tener **JDK** instalado (Java 8 o superior).

### Desde terminal

1. Sitúate en la carpeta raíz del proyecto y compila los archivos fuente (ajusta la ruta si usas paquetes):
   ```bash
   javac -d out Model/*.java