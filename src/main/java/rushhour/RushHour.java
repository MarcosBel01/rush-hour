package rushhour;

import rushhour.dominio.NivelRushHour;
import rushhour.dominio.Posicion;
import rushhour.dominio.Vehiculo;
import rushhour.dominio.VerificadorNivel;

public class RushHour {

    /**
     * QUE: Inicia la aplicacion de linea de comandos.
     * POR QUE: El laboratorio exige ejecutar el programa como java -jar rushhour.jar accion parametros.
     */
    public static void main(String[] args) {
        ejecutar(args);
    }

    /**
     * QUE: Selecciona la accion solicitada y delega su ejecucion.
     * POR QUE: Mantiene el punto de entrada pequeno y separa la interpretacion de acciones.
     */
    private static void ejecutar(String[] args) {
        if (args.length == 0) {
            return;
        }

        if ("verify".equals(args[0])) {
            ejecutarVerify(args);
        } else if ("question".equals(args[0])) {
            ejecutarQuestion(args);
        }
    }

    /**
     * QUE: Ejecuta la accion verify e imprime el codigo de validacion.
     * POR QUE: La tarea T1 pide devolver un entero asociado al primer error detectado en el nivel.
     */
    private static void ejecutarVerify(String[] args) {
        String cadena = valorDeParametro(args, "-s");
        System.out.print(VerificadorNivel.verificar(cadena));
    }

    /**
     * QUE: Ejecuta la accion question sobre un nivel Rush Hour.
     * POR QUE: La tarea T1 agrupa varias consultas del dominio bajo una misma accion.
     */
    private static void ejecutarQuestion(String[] args) {
        String cadena = valorDeParametro(args, "-s");
        if (cadena == null || VerificadorNivel.verificar(cadena) != 0) {
            return;
        }

        NivelRushHour nivel = NivelRushHour.desdeCadena(cadena);

        if (contieneParametro(args, "--howmany")) {
            System.out.print(nivel.contarVehiculos());
            return;
        }

        String vehiculoWhereis = valorDeParametro(args, "--whereis");
        if (vehiculoWhereis != null && !vehiculoWhereis.isEmpty()) {
            imprimirPosiciones(nivel.obtenerVehiculo(vehiculoWhereis.charAt(0)));
            return;
        }

        String vehiculoSize = valorDeParametro(args, "--size");
        if (vehiculoSize != null && !vehiculoSize.isEmpty()) {
            Vehiculo vehiculo = nivel.obtenerVehiculo(vehiculoSize.charAt(0));
            if (vehiculo != null) {
                System.out.print(vehiculo.obtenerTamano());
            }
            return;
        }

        String celda = valorDeParametro(args, "--what");
        if (celda != null) {
            Posicion posicion = Posicion.desdeTexto(celda);
            if (posicion != null && posicion.estaDentroDelTablero()) {
                System.out.print(nivel.obtenerContenido(posicion));
            }
        }
    }

    /**
     * QUE: Busca el valor que aparece justo despues de un parametro.
     * POR QUE: Las acciones del laboratorio usan parametros simples de la forma clave valor.
     */
    private static String valorDeParametro(String[] args, String parametro) {
        for (int indice = 0; indice < args.length - 1; indice++) {
            if (parametro.equals(args[indice])) {
                return args[indice + 1];
            }
        }
        return null;
    }

    /**
     * QUE: Comprueba si un parametro esta presente en la linea de comandos.
     * POR QUE: Algunas consultas, como --howmany, no necesitan valor adicional.
     */
    private static boolean contieneParametro(String[] args, String parametro) {
        for (String argumento : args) {
            if (parametro.equals(argumento)) {
                return true;
            }
        }
        return false;
    }

    /**
     * QUE: Imprime todas las posiciones ocupadas por un vehiculo sin espacios.
     * POR QUE: El formato esperado por los tests concatena las celdas como (fila,columna).
     */
    private static void imprimirPosiciones(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return;
        }

        StringBuilder texto = new StringBuilder();
        for (Posicion posicion : vehiculo.obtenerPosiciones()) {
            texto.append(posicion);
        }
        System.out.print(texto);
    }
}

