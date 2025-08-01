package Persistencia;
import Modelo.Proyecto;
import java.util.ArrayList;
public class ProyectoDAO {
    public ArrayList<Proyecto> proyectos = new ArrayList<>();

    public void guardar(Proyecto p) {
        proyectos.add(p);
        System.out.println("Proyecto guardado: " + p.nombre);
    }

    public ArrayList<Proyecto> obtenerTodos() {
        return proyectos;
    }
}
