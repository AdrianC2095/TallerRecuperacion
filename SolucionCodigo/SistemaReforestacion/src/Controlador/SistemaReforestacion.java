package Controlador;
import Modelo.Jornada;
import Modelo.Proyecto;
import Modelo.Voluntario;
import java.util.ArrayList;

public class SistemaReforestacion {
    public ArrayList<Proyecto> proyectos;
    public ArrayList<Voluntario> voluntarios;

    public SistemaReforestacion() {
        proyectos = new ArrayList<>();
        voluntarios = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto p) {
        proyectos.add(p);
    }

    public void agregarVoluntario(Voluntario v) {
        voluntarios.add(v);
    }

    public Voluntario buscarVoluntario(String nombre) {
        for (Voluntario v : voluntarios) {
            if (v.nombre.equals(nombre)) {
                return v;
            }
        }
        return null;
    }

    public Proyecto buscarProyecto(String nombre) {
        for (Proyecto p : proyectos) {
            if (p.nombre.equals(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void registrarJornada(String nombreProyecto, String nombreVoluntario, int arboles) {
        Proyecto p = buscarProyecto(nombreProyecto);
        Voluntario v = buscarVoluntario(nombreVoluntario);

        if (p != null && v != null) {
            new Jornada(p, v, arboles);
        } else {
            System.out.println("Error: Proyecto o voluntario no encontrado.");
        }
    }

    public void mostrarReporteGeneral() {
        for (Proyecto p : proyectos) {
            p.mostrarDetalles();
            System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
            System.out.println("Responsable: " + p.responsable);
            System.out.println("Parroquia: " + p.parroquia);
            System.out.println("-----------------------------");
        }
    }

    public void mostrarReportePorVoluntario() {
        for (Voluntario v : voluntarios) {
            System.out.println("Voluntario: " + v.nombre);
            System.out.println("Total árboles sembrados: " + v.totalArbolesSembrados());
            System.out.println("-----------------------------");
        }
    }
}
