package rushhour.dominio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class NivelRushHour {
    public static final int TAMANO = 6;
    public static final int LONGITUD_CADENA = TAMANO * TAMANO;
    public static final char CELDA_VACIA = 'o';

    private final String cadena;
    private final Map<Character, Vehiculo> vehiculos;

    /**
     * QUE: Construye un nivel a partir de su cadena y el mapa de vehiculos detectado.
     * POR QUE: Centraliza la representacion interna para reutilizarla en verificaciones y consultas.
     */
    private NivelRushHour(String cadena, Map<Character, Vehiculo> vehiculos) {
        this.cadena = cadena;
        this.vehiculos = vehiculos;
    }

    /**
     * QUE: Crea un nivel Rush Hour desde la serializacion de 36 caracteres.
     * POR QUE: La cadena del enunciado es la representacion comun de estado para todas las tareas.
     */
    public static NivelRushHour desdeCadena(String cadena) {
        Map<Character, List<Posicion>> posicionesPorVehiculo = new TreeMap<Character, List<Posicion>>();

        for (int indice = 0; indice < cadena.length(); indice++) {
            char contenido = cadena.charAt(indice);
            if (contenido == CELDA_VACIA || !Character.isUpperCase(contenido)) {
                continue;
            }

            List<Posicion> posiciones = posicionesPorVehiculo.get(contenido);
            if (posiciones == null) {
                posiciones = new ArrayList<Posicion>();
                posicionesPorVehiculo.put(contenido, posiciones);
            }
            posiciones.add(Posicion.desdeIndice(indice));
        }

        Map<Character, Vehiculo> vehiculos = new TreeMap<Character, Vehiculo>();
        for (Map.Entry<Character, List<Posicion>> entrada : posicionesPorVehiculo.entrySet()) {
            vehiculos.put(entrada.getKey(), new Vehiculo(entrada.getKey(), entrada.getValue()));
        }

        return new NivelRushHour(cadena, vehiculos);
    }

    /**
     * QUE: Devuelve el contenido de una posicion concreta del tablero.
     * POR QUE: La consulta --what necesita traducir una celda fila,columna al caracter almacenado.
     */
    public char obtenerContenido(Posicion posicion) {
        return cadena.charAt(posicion.obtenerIndice());
    }

    /**
     * QUE: Busca un vehiculo por su letra identificadora.
     * POR QUE: Las consultas --whereis y --size operan sobre un vehiculo concreto.
     */
    public Vehiculo obtenerVehiculo(char letra) {
        return vehiculos.get(letra);
    }

    /**
     * QUE: Devuelve todos los vehiculos del nivel ordenados alfabeticamente.
     * POR QUE: Las validaciones y tareas posteriores necesitan un recorrido estable por letra.
     */
    public Collection<Vehiculo> obtenerVehiculos() {
        return vehiculos.values();
    }

    /**
     * QUE: Cuenta los vehiculos distintos presentes en el nivel.
     * POR QUE: La consulta --howmany pide el numero de letras de vehiculo diferentes.
     */
    public int contarVehiculos() {
        return vehiculos.size();
    }
}

