package mx.com.cuh.mapas.flyweight;

/**
 * Interfaz Flyweight: define la operacion que recibe el estado extrinseco
 * (coordenadas y capa del mapa) en el momento de renderizar o colocar el elemento.
 */
public interface TipoElementoMapa {
    void renderizar(int posicionX, int posicionY, String capaMapa);
    String getClaveTipo();
}
