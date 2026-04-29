package rushhour.dominio;

public class VerificadorNivel {
    private static final char COCHE_ROJO = 'A';
    private static final int FILA_SALIDA = 2;

    /**
     * QUE: Verifica una cadena de nivel Rush Hour y devuelve el codigo de error correspondiente.
     * POR QUE: La accion verify de T1 debe detectar el primer incumplimiento siguiendo la prioridad del enunciado.
     */
    public static int verificar(String cadena) {
        if (cadena == null || cadena.length() != NivelRushHour.LONGITUD_CADENA) {
            return 1;
        }

        if (contieneCaracteresInvalidos(cadena)) {
            return 2;
        }

        NivelRushHour nivel = NivelRushHour.desdeCadena(cadena);
        Vehiculo cocheRojo = nivel.obtenerVehiculo(COCHE_ROJO);

        if (cocheRojo == null) {
            return 3;
        }

        if (!cocheRojo.ocupaFila(FILA_SALIDA)) {
            return 4;
        }

        if (!cocheRojo.estaHorizontal()) {
            return 5;
        }

        for (Vehiculo vehiculo : nivel.obtenerVehiculos()) {
            if (vehiculo.obtenerTamano() < 2) {
                return 6;
            }

            if (!vehiculo.ocupaSegmentoContinuoValido()) {
                return 7;
            }

            if (vehiculo.obtenerTamano() > 3) {
                return 6;
            }
        }

        return 0;
    }

    /**
     * QUE: Comprueba si la cadena contiene caracteres fuera de A-Z u o.
     * POR QUE: El enunciado solo permite letras mayusculas para vehiculos y o minuscula para celdas vacias.
     */
    private static boolean contieneCaracteresInvalidos(String cadena) {
        for (int indice = 0; indice < cadena.length(); indice++) {
            char caracter = cadena.charAt(indice);
            if (caracter != NivelRushHour.CELDA_VACIA && (caracter < 'A' || caracter > 'Z')) {
                return true;
            }
        }
        return false;
    }
}

