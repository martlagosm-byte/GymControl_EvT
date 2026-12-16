package cl.gymcontrol;

/**
 * Punto de entrada para ejecutar desde el IDE (IntelliJ, NetBeans, Eclipse).
 * Si se ejecuta directamente una clase que extiende Application con JavaFX en el
 * classpath, Java muestra "JavaFX runtime components are missing". Esta clase
 * intermedia no extiende Application y evita ese error.
 */
public class Launcher {
    public static void main(String[] args) {
        GymControlApp.main(args);
    }
}
