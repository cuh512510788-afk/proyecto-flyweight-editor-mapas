# Editor de Mapas / Videojuego — Patrón de Diseño Flyweight

## 1. Problema y Caso de Uso
En un editor de mapas o videojuego es habitual colocar decenas o miles de elementos repetidos —como pinos, rocas o antorchas— en distintas coordenadas. Si cada elemento del mapa duplica su textura, color base o geometría pesada en memoria, el consumo de memoria crece innecesariamente.

Este proyecto implementa en Java el patrón estructural **Flyweight** para separar el **estado intrínseco** (compartido y reutilizable) del **estado extrínseco** (específico de cada ubicación en el mapa) mediante una fábrica con caché por clave.

---

## 2. Patrón Aplicado: Estados, Fábrica y Limitaciones
* **Estado intrínseco (`TipoElementoMapaConcreto`):** Es la información inmutable y compartida entre múltiples ubicaciones del mismo tipo (por ejemplo, `tipo`, `textura` y `colorBase`). Se almacena una sola vez por clave dentro de la fábrica.
* **Estado extrínseco (`ElementoUbicadoMapa` / parámetros de `renderizar`):** Es el contexto variable de cada aparición en el mapa (por ejemplo, `posicionX`, `posicionY` y `capaMapa`). Se pasa o asocia externamente al ejecutar la operación sin duplicar el objeto pesado.
* **Función de la fábrica (`FabricaTiposElementoMapa`):** Administra una caché (`Map<String, TipoElementoMapa>`) indexada por clave intrínseca. Si la clave ya existe, devuelve la misma instancia compartida; si no, crea la instancia una sola vez y la registra.

### Limitación de Separar y Administrar Ambos Estados
* **Complejidad de coordinación y diseño:** Dividir un objeto en estado intrínseco y extrínseco exige decidir con precisión qué datos son realmente compartibles e inmutables y cuáles dependen del contexto. Si el estado extrínseco no se calcula o pasa correctamente al renderizar, el elemento puede dibujarse en la coordenada o capa equivocada.
* **Costo de tiempo de CPU frente a ahorro de memoria:** Aunque reduce el uso de memoria al evitar duplicados intrínsecos, ensamblar o pasar el estado extrínseco en cada llamada de dibujo puede añadir un ligero costo de cómputo si el número de elementos es pequeño o si las propiedades difieren demasiado entre instancias.

---

## 3. Estructura de Carpetas
```text
proyecto-flyweight-editor-mapas/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/mapas/
        ├── Main.java
        ├── contexto/
        │   ├── EditorMapaJuego.java
        │   └── ElementoUbicadoMapa.java
        └── flyweight/
            ├── FabricaTiposElementoMapa.java
            ├── TipoElementoMapa.java
            └── TipoElementoMapaConcreto.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. No requiere dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.mapas.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.mapas.Main
```
