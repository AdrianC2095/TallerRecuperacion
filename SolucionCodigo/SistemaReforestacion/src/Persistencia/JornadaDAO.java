package Persistencia;
import Modelo.Jornada;
import java.util.ArrayList;
public class JornadaDAO {
    public ArrayList<Jornada> jornadas = new ArrayList<>();

    public void guardar(Jornada j) {
        jornadas.add(j);
        System.out.println("Jornada registrada: " + j.voluntario.nombre + " sembró " + j.arbolesSembrados);
    }

    public ArrayList<Jornada> obtenerTodas() {
        return jornadas;
    }
}
