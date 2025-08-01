package Utilidades;
public class Validador {
    public static boolean esNombreValido(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public static boolean esCantidadValida(int cantidad) {
        return cantidad >= 0;
    }
}
