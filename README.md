# SysCanvas: Plataforma de Gestión Visual de Requerimientos

Plataforma digital interactiva desarrollada en Java orientada a estandarizar la documentación, el análisis visual y la trazabilidad de requerimientos en proyectos de desarrollo y construcción. El sistema centraliza la información mediante un enfoque visual tipo "Canvas", eliminando la ambigüedad de la documentación tradicional no estructurada[cite: 7].

## Arquitectura y Tecnologías
*   **Lenguaje de Desarrollo:** Java (Programación Orientada a Objetos)[cite: 8]
*   **Interfaz Gráfica (GUI):** Java Swing[cite: 8]
*   **Estructura de Datos:** Manejo avanzado de colecciones (Maps, Lists) para el control de estados y versionamiento en memoria[cite: 8].
*   **Modelado y Análisis:** UML (Casos de Uso, Actividades, Colaboración), BPMN, IDEF0[cite: 7].

## Funcionalidades Principales (Core Business)
El sistema fue diseñado tras un modelado exhaustivo de los procesos actuales (AS-IS) y la propuesta de mejora (TO-BE), implementando las siguientes soluciones[cite: 7]:

1.  **Canvas por Proyecto:** Entorno visual para gestionar tareas y entregables divididos en etapas de ciclo de vida (`Planificado`, `Ejecutado`, `Terminado`)[cite: 8]. Incluye trazabilidad mediante un historial de cambios automatizado y registro de especificaciones[cite: 8].
2.  **Mural de Ideas (Canvas Libre):** Espacio de trabajo dinámico para la recolección temprana de requerimientos (Brainstorming) y notas técnicas[cite: 8].
3.  **Gestión de Estados:** Control de ciclo de vida del proyecto (En Uso / Cerrado) para habilitar la edición por analistas o restringir a modo lectura para usuarios finales y validadores[cite: 7, 8].

## Interfaces del Sistema

### Menú Principal
![Interfaz Principal](MOCKUPS/Interfaz%20principal.jpg)

### Entorno de Trabajo: Canvas por Proyecto
![Canvas por Proyecto](MOCKUPS/Canvas%20por%20Proyecto.jpg)

### Módulo de Ideación: Canvas Libre
![Canvas Libre](MOCKUPS/Canvas%20Libre.jpg)

## Documentación de Ingeniería de Software
El proyecto incluye un modelado formal de sistemas de información, detallando las reglas de negocio, los Casos de Uso del Negocio (CUN), Casos de Uso del Sistema (CUS) y diagramas de actividades[cite: 7]. 
*   [Ver Documento Completo de Análisis y Diseño de Sistemas (PDF)](Proyecto_SysCanvas.pdf)
