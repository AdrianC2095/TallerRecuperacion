package Persistencia;
import Modelo.Voluntario;
import java.util.ArrayList;
public class VoluntarioDAO {
    public ArrayList<Voluntario> voluntarios = new ArrayList<>();

    public void guardar(Voluntario v) {
        voluntarios.add(v);
        System.out.println("Voluntario guardado: " + v.nombre);
    }

    public ArrayList<Voluntario> obtenerTodos() {
        return voluntarios;
    }
}
