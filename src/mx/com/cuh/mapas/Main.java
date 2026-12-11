package mx.com.cuh.mapas;

import mx.com.cuh.mapas.contexto.EditorMapaJuego;
import mx.com.cuh.mapas.contexto.ElementoUbicadoMapa;
import mx.com.cuh.mapas.flyweight.FabricaTiposElementoMapa;
import mx.com.cuh.mapas.flyweight.TipoElementoMapa;

public class Main {
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("    DEMOSTRACION PATRON FLYWEIGHT - EDITOR DE MAPAS / VIDEOJUEGO   ");
        System.out.println("===================================================================\n");

        FabricaTiposElementoMapa fabrica = new FabricaTiposElementoMapa();
        EditorMapaJuego editor = new EditorMapaJuego(fabrica);

        // Colocar multiples arboles, rocas y antorchas en distintas posiciones
        editor.colocarElemento("ARBOL_PINO", "corteza_pino_4k.png", "#1E4620", 10, 25, "BOSQUE_NORTE");
        editor.colocarElemento("ARBOL_PINO", "corteza_pino_4k.png", "#1E4620", 42, 80, "BOSQUE_NORTE");
        editor.colocarElemento("ARBOL_PINO", "corteza_pino_4k.png", "#1E4620", 115, 64, "BOSQUE_ESTE");
        editor.colocarElemento("ROCA_GRANITO", "granito_fisurado_2k.png", "#64748B", 18, 92, "BOSQUE_NORTE");
        editor.colocarElemento("ROCA_GRANITO", "granito_fisurado_2k.png", "#64748B", 130, 140, "SENDERO_MONTANA");
        editor.colocarElemento("ANTORCHA_MURO", "llama_animada_512.png", "#F59E0B", 55, 12, "FORTALEZA_ENTRADA");

        editor.renderizarEscena();

        // Comprobacion explicita de identidad de instancia por clave
        TipoElementoMapa pinoA = fabrica.obtenerTipoElemento("ARBOL_PINO", "corteza_pino_4k.png", "#1E4620");
        TipoElementoMapa pinoB = fabrica.obtenerTipoElemento("ARBOL_PINO", "corteza_pino_4k.png", "#1E4620");
        System.out.println("\n[Verificacion] Misma instancia en memoria para ARBOL_PINO? " + (pinoA == pinoB));
        System.out.println("[Resumen] Objetos en mapa: " + editor.totalElementosColocados()
                + " | Instancias Flyweight creadas: " + fabrica.totalTiposEnCache());
    }
}
