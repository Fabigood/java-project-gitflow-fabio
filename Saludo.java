public class Saludo {
    public String generarSaludo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            nombre = "Mundo";
        }
        return "Hola, " + nombre + ". Bienvenido al proyecto Java.";
    }

    public String generarSaludo(String nombre, String version) {
        return generarSaludo(nombre) + " Estás usando la versión " + version + ".";
    }
}
