package mx.com.cuh.mapas.contexto;

import java.util.ArrayList;
import java.util.List;
import mx.com.cuh.mapas.flyweight.FabricaTiposElementoMapa;
import mx.com.cuh.mapas.flyweight.TipoElementoMapa;

/**
 * Cliente / Editor de mapas: coloca multiples elementos repetidos en distintas
 * coordenadas reutilizando las instancias proporcionadas por la fabrica.
 */
public class EditorMapaJuego {
    private final FabricaTiposElementoMapa fabrica;
    private final List<ElementoUbicadoMapa> elementosEnMapa = new ArrayList<>();

    public EditorMapaJuego(FabricaTiposElementoMapa fabrica) {
        this.fabrica = fabrica;
    }

    public void colocarElemento(String tipo, String textura, String colorBase, int x, int y, String capa) {
        TipoElementoMapa flyweight = fabrica.obtenerTipoElemento(tipo, textura, colorBase);
        elementosEnMapa.add(new ElementoUbicadoMapa(x, y, capa, flyweight));
    }

    public void renderizarEscena() {
        System.out.println("\n--- Renderizando escena con " + elementosEnMapa.size()
                + " elementos colocados y " + fabrica.totalTiposEnCache()
                + " instancias Flyweight en cache ---");
        for (ElementoUbicadoMapa elemento : elementosEnMapa) {
            elemento.dibujar();
        }
    }

    public int totalElementosColocados() {
        return elementosEnMapa.size();
    }
}
