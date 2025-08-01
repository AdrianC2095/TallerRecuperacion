package Modelo;
import java.util.ArrayList;
public class Voluntario {
    public String nombre;
    public ArrayList<Jornada> jornadas;

    public Voluntario(String nombre) {
        this.nombre = nombre;
        this.jornadas = new ArrayList<>();
    }

    public void agregarJornada(Jornada jornada) {
        jornadas.add(jornada);
    }

    public int totalArbolesSembrados() {
        int total = 0;
        for (Jornada j : jornadas) {
            total += j.arbolesSembrados;
        }
        return total;
    }
}