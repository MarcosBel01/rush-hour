package rushhour.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vehiculo {
    private final char letra;
    private final List<Posicion> posiciones;

    /**
     * QUE: Construye un vehiculo con su letra y las posiciones que ocupa.
     * POR QUE: El nivel identifica cada vehiculo mediante una letra mayuscula compartida por sus celdas.
     */
    public Vehiculo(char letra, List<Posicion> posiciones) {
        this.letra = letra;
        List<Posicion> copia = new ArrayList<Posicion>(posiciones);
        Collections.sort(copia);
        this.posiciones = Collections.unmodifiableList(copia);
    }

    /**
     * QUE: Devuelve la letra que identifica al vehiculo.
     * POR QUE: Las acciones y consultas usan esta letra como nombre del vehiculo.
     */
    public char obtenerLetra() {
        return letra;
    }

    /**
     * QUE: Devuelve las posiciones ocupadas por el vehiculo.
     * POR QUE: La consulta --whereis y las validaciones necesitan conocer sus celdas.
     */
    public List<Posicion> obtenerPosiciones() {
        return posiciones;
    }

    /**
     * QUE: Devuelve el numero de celdas ocupadas por el vehiculo.
     * POR QUE: La consulta --size y la validacion de longitud dependen de este dato.
     */
    public int obtenerTamano() {
        return posiciones.size();
    }

    /**
     * QUE: Comprueba si alguna celda del vehiculo esta en una fila concreta.
     * POR QUE: El coche rojo debe encontrarse en la fila de salida del tablero.
     */
    public boolean ocupaFila(int fila) {
        for (Posicion posicion : posiciones) {
            if (posicion.obtenerFila() == fila) {
                return true;
            }
        }
        return false;
    }

    /**
     * QUE: Comprueba si el vehiculo esta colocado horizontalmente y sin huecos.
     * POR QUE: El coche rojo debe ser horizontal y los vehiculos validos forman segmentos continuos.
     */
    public boolean estaHorizontal() {
        if (posiciones.size() < 2) {
            return false;
        }

        int fila = posiciones.get(0).obtenerFila();
        for (int indice = 0; indice < posiciones.size(); indice++) {
            Posicion posicion = posiciones.get(indice);
            if (posicion.obtenerFila() != fila || posicion.obtenerColumna() != posiciones.get(0).obtenerColumna() + indice) {
                return false;
            }
        }
        return true;
    }

    /**
     * QUE: Comprueba si el vehiculo esta colocado verticalmente y sin huecos.
     * POR QUE: Los coches y camiones tambien pueden ocupar segmentos verticales validos.
     */
    public boolean estaVertical() {
        if (posiciones.size() < 2) {
            return false;
        }

        int columna = posiciones.get(0).obtenerColumna();
        for (int indice = 0; indice < posiciones.size(); indice++) {
            Posicion posicion = posiciones.get(indice);
            if (posicion.obtenerColumna() != columna || posicion.obtenerFila() != posiciones.get(0).obtenerFila() + indice) {
                return false;
            }
        }
        return true;
    }

    /**
     * QUE: Comprueba si las celdas del vehiculo forman un unico segmento recto y continuo.
     * POR QUE: Una misma letra separada en grupos distintos indica un vehiculo duplicado o mal formado.
     */
    public boolean ocupaSegmentoContinuoValido() {
        return posiciones.size() == 1 || estaHorizontal() || estaVertical();
    }
}

