package rushhour.dominio;

public class Posicion implements Comparable<Posicion> {
    private final int fila;
    private final int columna;

    /**
     * QUE: Construye una posicion de tablero con fila y columna.
     * POR QUE: Las consultas del enunciado identifican las celdas mediante coordenadas.
     */
    public Posicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    /**
     * QUE: Convierte un indice lineal de la cadena en una posicion fila,columna.
     * POR QUE: La serializacion del nivel esta en orden de lectura por filas.
     */
    public static Posicion desdeIndice(int indice) {
        return new Posicion(indice / NivelRushHour.TAMANO, indice % NivelRushHour.TAMANO);
    }

    /**
     * QUE: Interpreta una posicion escrita como fila,columna.
     * POR QUE: La consulta --what recibe la celda en ese formato textual.
     */
    public static Posicion desdeTexto(String texto) {
        String[] partes = texto.split(",");
        if (partes.length != 2) {
            return null;
        }

        try {
            return new Posicion(Integer.parseInt(partes[0]), Integer.parseInt(partes[1]));
        } catch (NumberFormatException excepcion) {
            return null;
        }
    }

    /**
     * QUE: Devuelve la fila de la posicion.
     * POR QUE: Las validaciones de orientacion y fila de salida necesitan consultar esta coordenada.
     */
    public int obtenerFila() {
        return fila;
    }

    /**
     * QUE: Devuelve la columna de la posicion.
     * POR QUE: Las validaciones de orientacion y continuidad necesitan consultar esta coordenada.
     */
    public int obtenerColumna() {
        return columna;
    }

    /**
     * QUE: Convierte la posicion a indice dentro de la cadena del nivel.
     * POR QUE: La consulta --what necesita acceder directamente al caracter serializado.
     */
    public int obtenerIndice() {
        return fila * NivelRushHour.TAMANO + columna;
    }

    /**
     * QUE: Comprueba que la posicion pertenece al tablero 6x6.
     * POR QUE: Evita acceder fuera de los limites cuando se consulta una celda.
     */
    public boolean estaDentroDelTablero() {
        return fila >= 0 && fila < NivelRushHour.TAMANO && columna >= 0 && columna < NivelRushHour.TAMANO;
    }

    /**
     * QUE: Ordena posiciones primero por fila y despues por columna.
     * POR QUE: El formato de salida de --whereis sigue el orden de lectura del tablero.
     */
    @Override
    public int compareTo(Posicion otra) {
        if (fila != otra.fila) {
            return fila - otra.fila;
        }
        return columna - otra.columna;
    }

    /**
     * QUE: Representa la posicion como (fila,columna).
     * POR QUE: El enunciado exige ese formato exacto para listar celdas.
     */
    @Override
    public String toString() {
        return "(" + fila + "," + columna + ")";
    }
}

