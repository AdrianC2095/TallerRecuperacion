package Utilidades;
import Modelo.Jornada;
import Modelo.Proyecto;
import Modelo.Voluntario;
import Persistencia.JornadaDAO;
import Persistencia.ProyectoDAO;
import Persistencia.VoluntarioDAO;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorCSV {

    public static void importarDesdeArchivo(
        String rutaArchivo,
        JornadaDAO jornadaDAO,
        ProyectoDAO proyectoDAO,
        VoluntarioDAO voluntarioDAO
    ) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            br.readLine(); // Saltar encabezado

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");

                String nombreProyecto = partes[0].trim();
                String nombreVoluntario = partes[1].trim();
                int cantidad = Integer.parseInt(partes[2].trim());

                Proyecto proyecto = buscarProyecto(nombreProyecto, proyectoDAO);
                Voluntario voluntario = buscarVoluntario(nombreVoluntario, voluntarioDAO);

                if (proyecto != null && voluntario != null && Validador.esCantidadValida(cantidad)) {
                    Jornada jornada = new Jornada(proyecto, voluntario, cantidad);
                    jornadaDAO.guardar(jornada);
                } else {
                    System.out.println("Datos inválidos o no encontrados: " + linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    private static Proyecto buscarProyecto(String nombre, ProyectoDAO dao) {
        for (Proyecto p : dao.obtenerTodos()) {
            if (p.nombre.equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    private static Voluntario buscarVoluntario(String nombre, VoluntarioDAO dao) {
        for (Voluntario v : dao.obtenerTodos()) {
            if (v.nombre.equalsIgnoreCase(nombre)) return v;
        }
        return null;
    }
}