package mx.com.cuh.mapas.flyweight;

/**
 * Flyweight concreto: conserva EXCLUSIVAMENTE el estado intrinseco compartido
 * (tipo de elemento, textura y color base) y recibe el estado extrinseco
 * (posicionX, posicionY, capaMapa) al ejecutar la operacion.
 */
public class TipoElementoMapaConcreto implements TipoElementoMapa {
    private final String tipo;
    private final String textura;
    private final String colorBase;
    private final String firmaMallaCompartida;

    public TipoElementoMapaConcreto(String tipo, String textura, String colorBase) {
        this.tipo = tipo;
        this.textura = textura;
        this.colorBase = colorBase;
        this.firmaMallaCompartida = "MALLA_3D_" + tipo.toUpperCase() + "_" + Integer.toHexString(hashCode());
    }

    @Override
    public void renderizar(int posicionX, int posicionY, String capaMapa) {
        System.out.println("  [Render Mapa | Capa: " + capaMapa + "] Tipo=" + tipo
                + " | Textura=" + textura
                + " | Color=" + colorBase
                + " | Posicion=(" + posicionX + ", " + posicionY + ")"
                + " | InstanciaCompartida=" + firmaMallaCompartida);
    }

    @Override
    public String getClaveTipo() {
        return tipo;
    }
}
