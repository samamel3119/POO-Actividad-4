package Ejercicio4;

public class EquipoMaratonProgramacion {
    String nombreEquipo;
    String universidad;
    String lenguajeProgramacion;
    Programador[] programadores;
    int tamañoEquipo;

    EquipoMaratonProgramacion(String nombreEquipo, String universidad, String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        this.tamañoEquipo = 0;
        this.programadores = new Programador[3];
    }

    boolean estaLleno() {
        return tamañoEquipo == programadores.length;
    }

    void añadir(Programador programador) throws Exception {
        if (estaLleno()) {
            throw new Exception("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamañoEquipo] = programador;
        tamañoEquipo++;
    }

    static void validarCampo(String campo) throws Exception {
        if (campo == null || campo.trim().isEmpty()) {
            throw new Exception("El campo no puede estar vacío.");
        }
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre no puede tener dígitos.");
            }
        }
        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 caracteres.");
        }
    }

    static void validarContraseña(String contraseña, String confirmacion) throws Exception {
        if (contraseña == null || confirmacion == null) {
            throw new Exception("La contraseña no puede ser nula.");
        }
        if (contraseña.length() < 8) {
            throw new Exception("La contraseña debe tener mínimo 8 caracteres.");
        }
        boolean tieneLetra = false;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (int i = 0; i < contraseña.length(); i++) {
            char c = contraseña.charAt(i);
            if (Character.isWhitespace(c)) {
                throw new Exception("La contraseña no debe tener espacios en blanco.");
            }
            if (Character.isLetter(c)) {
                tieneLetra = true;
            }
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                tieneEspecial = true;
            }
        }

        if (!tieneLetra) {
            throw new Exception("La contraseña debe tener por lo menos un carácter alfabético.");
        }
        if (!tieneMayuscula) {
            throw new Exception("La contraseña debe tener por lo menos un carácter en mayúscula.");
        }
        if (!tieneNumero) {
            throw new Exception("La contraseña debe tener por lo menos un número.");
        }
        if (!tieneEspecial) {
            throw new Exception("La contraseña debe tener por lo menos un carácter especial.");
        }
        if (!contraseña.equals(confirmacion)) {
            throw new Exception("Las dos contraseñas no son iguales.");
        }
    }
}