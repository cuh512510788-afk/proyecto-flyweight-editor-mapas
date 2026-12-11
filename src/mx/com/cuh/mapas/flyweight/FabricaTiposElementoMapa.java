package mx.com.cuh.mapas.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * Fabrica Flyweight: mantiene una cache de instancias intrinsecas por clave
 * y devuelve la misma instancia cuando se solicita un tipo ya registrado.
 */
public class FabricaTiposElementoMapa {
    private final Map<String, TipoElementoMapa> cachePorTipo = new HashMap<>();

    public TipoElementoMapa obtenerTipoElemento(String tipo, String textura, String colorBase) {
        String clave = tipo.trim().toUpperCase();
        if (!cachePorTipo.containsKey(clave)) {
            System.out.println("[FabricaFlyweight] Creando nueva instancia compartida para clave '" + clave + "'...");
            cachePorTipo.put(clave, new TipoElementoMapaConcreto(clave, textura, colorBase));
        } else {
            System.out.println("[FabricaFlyweight] Reutilizando instancia en cache para clave '" + clave + "'.");
        }
        return cachePorTipo.get(clave);
    }

    public int totalTiposEnCache() {
        return cachePorTipo.size();
    }
}
