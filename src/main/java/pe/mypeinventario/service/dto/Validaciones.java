package pe.mypeinventario.service.dto;

import java.util.regex.Pattern;
import pe.mypeinventario.exception.OperacionInvalidaException;

/** Validaciones de texto que comparten las solicitudes. */
final class Validaciones {

    private static final Pattern CORREO = Pattern.compile("^[^@\\s]+@[^@\\s.]+\\.[^@\\s]+$");
    private static final Pattern CELULAR = Pattern.compile("\\d{9}");
    /** Letras (con tildes y ñ), espacios y los signos . ' & , - ; sin dígitos. */
    private static final Pattern SOLO_LETRAS = Pattern.compile("[\\p{L}][\\p{L} .'&,-]*");

    private Validaciones() {
    }

    static String exigirTexto(String texto, String mensaje) {
        if (texto == null || texto.isBlank()) {
            throw new OperacionInvalidaException(mensaje);
        }
        return texto.trim();
    }

    static String textoOpcional(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }

    /** @return el correo sin espacios y en minúsculas, para que "A@x.pe" y "a@x.pe" sean el mismo */
    static String correoValido(String correo) {
        String limpio = exigirTexto(correo, "El correo es obligatorio").toLowerCase();
        if (!CORREO.matcher(limpio).matches()) {
            throw new OperacionInvalidaException("El correo no tiene un formato válido");
        }
        return limpio;
    }

    /** @return el texto sin espacios sobrantes, exigiendo que no contenga dígitos ni símbolos raros */
    static String textoSinNumeros(String texto, String mensajeVacio, String etiqueta) {
        String limpio = exigirTexto(texto, mensajeVacio);
        if (!SOLO_LETRAS.matcher(limpio).matches()) {
            throw new OperacionInvalidaException(etiqueta + " solo puede tener letras y espacios, sin números");
        }
        return limpio;
    }

    static String celularOpcional(String celular) {
        String limpio = textoOpcional(celular);
        if (limpio != null && !CELULAR.matcher(limpio).matches()) {
            throw new OperacionInvalidaException("El celular debe tener 9 dígitos");
        }
        return limpio;
    }

    private static String descripcion(int... largos) {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < largos.length; i++) {
            if (i > 0) {
                texto.append(i == largos.length - 1 ? " u " : ", ");
            }
            texto.append(largos[i]);
        }
        return texto.toString();
    }

    static String digitosExactos(String valor, String nombre, int... largos) {
        String limpio = exigirTexto(valor, "El " + nombre + " es obligatorio");
        for (int largo : largos) {
            if (limpio.matches("\\d{" + largo + "}")) {
                return limpio;
            }
        }
        throw new OperacionInvalidaException("El " + nombre + " debe tener " + descripcion(largos) + " dígitos");
    }
}
