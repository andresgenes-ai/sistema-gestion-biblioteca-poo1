# Sistema de Gestión de Biblioteca (POO en Java)

Proyecto integrador desarrollado para la asignatura **Programación I: Orientada a Objetos Básica** en la **Institución Universitaria Digital de Antioquia (IU Digital)**. El sistema automatiza la administración del catálogo bibliográfico, el registro de usuarios, el control de préstamos y devoluciones, y las búsquedas aplicando encapsulamiento, herencia y polimorfismo en Java[cite: 1, 2, 3].

##  Características y Arquitectura del Sistema

El diseño integra el modelado UML y los tres pilares de la Programación Orientada a Objetos:

* **Encapsulamiento y Ámbitos:** Protección estricta de atributos (`private` / `protected`), métodos de transición internos (`package-private`), constantes de clase (`static final`) y retorno de colecciones inmutables (`Collections.unmodifiableList`).
* **Herencia:**
  * **Jerarquía de Usuarios (`Usuario`):** Superclase abstracta especializada en `Estudiante` (límite de 3 préstamos), `Profesor` (límite de 10 préstamos) e `Investigador` (sin restricción).
  * **Jerarquía de Materiales (`MaterialBibliografico`):** Superclase abstracta especializada en `Libro` (15 días de plazo), `Revista` (3 días de plazo) y `Tesis` (consulta exclusiva en sala).
* **Polimorfismo:**
  * **Dinámico (`@Override`):** Evaluación autónoma en tiempo de ejecución mediante `puedePrestar()`, `getDiasPrestamo()` y `estaDisponible()`[cite: 3].
  * **Estático (Sobrecarga):** Métodos sobrecargados en `Biblioteca` (`prestarMaterial`, `buscarPorTitulo`) y en `Prestamo` (`cerrar`)[cite: 3].

##  Estructura del Repositorio

* `src/modelo/`: Código fuente completo en Java con todas las entidades y la clase de ejecución `Main.java`.
* `diagramas/`: Diagrama de clases UML actualizado en formato imagen (`.png`) y código fuente PlantUML (`.puml`).
* `docs/`: Documento técnico completo del proyecto integrador (`.pdf`).

##  Diagrama de Clases UML

![Diagrama de Clases UML](Galeria/<img width="982" height="817" alt="Captura de pantalla 2026-10-25 164427" src="https://github.com/user-attachments/assets/144cecc7-ba4f-4a7a-a132-b6c367f8fb47" />
)

##  Instrucciones para Ejecutar el Sistema

### Requisitos previos
* Tener instalado **Java Development Kit (JDK) 17** o superior.
* Un IDE de Java (IntelliJ IDEA, Eclipse, NetBeans o VS Code) o acceso a terminal/consola.

### Opción A: Ejecución desde Terminal / Consola
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/TU-USUARIO/sistema-gestion-biblioteca-poo.git](https://github.com/TU-USUARIO/sistema-gestion-biblioteca-poo.git)
   cd sistema-gestion-biblioteca-poo
