package mx.com.cuh.mapas.contexto;

import mx.com.cuh.mapas.flyweight.TipoElementoMapa;

/**
 * Contexto del mapa: almacena el estado extrinseco (posicionX, posicionY, capaMapa)
 * y referencia al Flyweight compartido que aporta el estado intrinseco.
 */
public class ElementoUbicadoMapa {
    private final int posicionX;
    private final int posicionY;
    private final String capaMapa;
    private final TipoElementoMapa tipoElemento;

    public ElementoUbicadoMapa(int posicionX, int posicionY, String capaMapa, TipoElementoMapa tipoElemento) {
        this.posicionX = posicionX;
        this.posicionY = posicionY;
        this.capaMapa = capaMapa;
        this.tipoElemento = tipoElemento;
    }

    public void dibujar() {
        tipoElemento.renderizar(posicionX, posicionY, capaMapa);
    }

    public TipoElementoMapa getTipoElemento() {
        return tipoElemento;
    }
}
