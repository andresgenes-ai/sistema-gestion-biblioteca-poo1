# 📚 Sistema de Gestión de Biblioteca (POO en Java)

Proyecto integrador desarrollado para la asignatura **Programación I: Orientada a Objetos Básica** del programa de **Tecnología en Desarrollo de Software** de la **IU Digital de Antioquia**.

## 📋 Descripción del Proyecto

El sistema automatiza las operaciones de inventario, registro de lectores, préstamos, devoluciones y consultas de una biblioteca aplicando los principios fundamentales de la **Programación Orientada a Objetos (POO)**: abstracción, encapsulamiento, herencia y polimorfismo, integrando de forma evolutiva los diseños de las unidades EA1, EA2 y EA3[cite: 1, 2, 3].

### Características principales
* **Gestión de Usuarios (Herencia y Polimorfismo):**
  * `Estudiante`: límite máximo de **3 materiales** prestados simultáneamente[cite: 3].
  * `Profesor`: límite máximo de **10 materiales** prestados simultáneamente[cite: 3].
  * `Investigador`: préstamos **sin restricción de cantidad**[cite: 3].
* **Catálogo Bibliográfico Extensible:**
  * `Libro`: plazo estándar de préstamo de **15 días**.
  * `Revista`: plazo reducido de **3 días**.
  * `Tesis`: consulta exclusiva en sala (no habilitada para préstamo externo).
* **Control Transaccional y Auditoría:**
  * Registro automático de fechas de préstamo, vencimiento y devolución mediante `java.time.LocalDate`[cite: 1].
  * Búsquedas sobrecargadas por título (general o filtrada por tipo de recurso) y por autor[cite: 1, 3].
  * Consulta en tiempo real de préstamos activos e historial completo[cite: 1].

---

## 🏗️ Arquitectura y Diagramas UML

* **Diagrama de Clases Integrado (PlantUML / PNG):** Disponible en [`diagramas/diagrama_clases_integrado.puml`](diagramas/diagrama_clases_integrado.puml) y [`diagramas/diagrama_clases_integrado.png`](diagramas/diagrama_clases_integrado.png).
* **Diagrama Inicial (EA1 - Excalidraw):** [Ver diseño preliminar](https://excalidraw.com/#json=fSRgrs1lyOilk3tl2og-N,W1XTvHWHTZGwdVQha92aiw)[cite: 2].
* **Documentación Técnica Completa:** Disponible en [`docs/Proyecto_Integrador_Sistema_Biblioteca.pdf`](docs/Proyecto_Integrador_Sistema_Biblioteca.pdf).

### Sustentaciones en Video
* **Unidad II (Encapsulamiento e Implementación):** [Ver video](https://docs.google.com/videos/d/1_j4_eTwSBMq531Xv12vwzgNhaZ14UH5tYX8IOL8len4/play?usp=sharing)[cite: 1]
* **Unidad III (Herencia y Polimorfismo):** [Ver video](https://docs.google.com/videos/d/1SSCjNLcDLCc7f-NI7rbJmdiwM89LtisSmaJI3I1xwh8/play?usp=sharing)[cite: 3]

---

## ⚙️ Requisitos Técnicos

* **Java Development Kit (JDK):** Versión 11 o superior (compatible con JDK 17 / 21 LTS).
* **IDE recomendado:** IntelliJ IDEA, Eclipse, NetBeans o Visual Studio Code con Extension Pack for Java.
* **Git** instalado para clonar el repositorio.

---

## 🚀 Instrucciones para Ejecutar el Sistema

### Opción 1: Desde la terminal (Línea de comandos)

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/TU-USUARIO/sistema-gestion-biblioteca-poo.git](https://github.com/TU-USUARIO/sistema-gestion-biblioteca-poo.git)
   cd sistema-gestion-biblioteca-poo
