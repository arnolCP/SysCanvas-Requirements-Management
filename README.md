# SysCanvas: Plataforma de Gestión Visual de Requerimientos

Plataforma digital interactiva desarrollada en Java orientada a estandarizar la documentación, el análisis visual y la trazabilidad de requerimientos en proyectos de desarrollo y construcción. El sistema centraliza la información mediante un enfoque visual tipo "Canvas", eliminando la ambigüedad de la documentación tradicional no estructurada.

## Arquitectura y Tecnologías
*   **Lenguaje de Desarrollo:** Java (Programación Orientada a Objetos)
*   **Interfaz Gráfica (GUI):** Java Swing
*   **Estructura de Datos:** Manejo avanzado de colecciones (Maps, Lists) para el control de estados y versionamiento en memoria.
*   **Modelado y Análisis:** UML (Casos de Uso, Actividades, Colaboración), BPMN, IDEF0.

## Funcionalidades Principales (Core Business)
El sistema fue diseñado tras un modelado exhaustivo de los procesos actuales (AS-IS) y la propuesta de mejora (TO-BE), implementando las siguientes soluciones:

1.  **Canvas por Proyecto:** Entorno visual para gestionar tareas y entregables divididos en etapas de ciclo de vida (`Planificado`, `Ejecutado`, `Terminado`). Incluye trazabilidad mediante un historial de cambios automatizado y registro de especificaciones.
2.  **Mural de Ideas (Canvas Libre):** Espacio de trabajo dinámico para la recolección temprana de requerimientos (Brainstorming) y notas técnicas.
3.  **Gestión de Estados:** Control de ciclo de vida del proyecto (En Uso / Cerrado) para habilitar la edición por analistas o restringir a modo lectura para usuarios finales y validadores.

## Interfaces del Sistema

### Menú Principal
![Interfaz Principal](MOCKUPS/Interfaz%20principal.jpg)

### Entorno de Trabajo: Canvas por Proyecto
![Canvas por Proyecto](MOCKUPS/Canvas%20por%20Proyecto.jpg)

### Módulo de Ideación: Canvas Libre
![Canvas Libre](MOCKUPS/Canvas%20Libre.jpg)

## Documentación de Ingeniería de Software
El proyecto incluye un modelado formal de sistemas de información, detallando las reglas de negocio, los Casos de Uso del Negocio (CUN), Casos de Uso del Sistema (CUS) y diagramas de actividades. 
*   [Ver Documento Completo de Análisis y Diseño de Sistemas (PDF)](Proyecto_SysCanvas.pdf)
