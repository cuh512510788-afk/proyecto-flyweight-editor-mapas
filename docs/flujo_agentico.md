# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java un editor de mapas o videojuego aplicando el patrón estructural **Flyweight** para reutilizar instancias por clave intrínseca y operar con estado extrínseco por ubicación, cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: editor de mapas o videojuego con elementos repetidos que comparten estado intrínseco (tipo, textura, color) y reciben estado extrínseco (posición y capa) al renderizarse.
* Criterios de aceptación: Flyweight concreto solo con estado intrínseco y recepción de datos extrínsecos al operar, fábrica con caché que devuelve la misma instancia para la misma clave, demostración de múltiples ubicaciones reutilizando instancias y explicación en `README.md` de ambos estados, la fábrica y la limitación de separar y administrar los estados.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Separación de estados:** Definición de `TipoElementoMapaConcreto` (intrínseco) y `ElementoUbicadoMapa` / parámetros de `renderizar` (extrínseco).
2. **Implementación en Java:** Codificación de `TipoElementoMapa`, `TipoElementoMapaConcreto`, `FabricaTiposElementoMapa`, `ElementoUbicadoMapa`, `EditorMapaJuego` y `Main`.
3. **Diagramación UML en SVG:** Creación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Validación:** Verificación de compilación, reutilización de instancias por clave y conformidad de formatos.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño arquitectónico, redacción de código Java y documentación técnica, y generación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Creación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución en consola.

## 5. Archivos Generados
* `src/mx/com/cuh/mapas/Main.java`
* `src/mx/com/cuh/mapas/flyweight/TipoElementoMapa.java`
* `src/mx/com/cuh/mapas/flyweight/TipoElementoMapaConcreto.java`
* `src/mx/com/cuh/mapas/flyweight/FabricaTiposElementoMapa.java`
* `src/mx/com/cuh/mapas/contexto/ElementoUbicadoMapa.java`
* `src/mx/com/cuh/mapas/contexto/EditorMapaJuego.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de estado intrínseco/extrínseco:** Se comprobó que `TipoElementoMapaConcreto` no guarda coordenadas `X`/`Y` ni capa como atributos de instancia, recibiéndolos al renderizar.
* **Comprobación de caché:** Se validó en consola que `FabricaTiposElementoMapa` crea una sola instancia por clave (`ARBOL_PINO`, `ROCA_GRANITO`, `ANTORCHA_MURO`) y la reutiliza en distintas posiciones.
* **Revisión de entregables:** Se verificó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los nombres/mensajes en español.
