package Ejercicio4;

public class Programador {
    String nombre;
    String apellidos;
    Programador(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }
    public String toString() {
        return nombre + " " + apellidos;
    }
}
