
import Modelo.Jornada;
import Modelo.Proyecto;
import Modelo.Voluntario;
import Persistencia.ConexionBD;
import Persistencia.JornadaDAO;
import Persistencia.ProyectoDAO;
import Persistencia.VoluntarioDAO;
import Utilidades.LectorCSV;

public class Ejecutor {
    public static void main(String[] args) {
        ConexionBD.conectar();

        ProyectoDAO proyectoDAO = new ProyectoDAO();
        VoluntarioDAO voluntarioDAO = new VoluntarioDAO();
        JornadaDAO jornadaDAO = new JornadaDAO();

        proyectoDAO.guardar(new Proyecto("Reverdecer Centro"));
        voluntarioDAO.guardar(new Voluntario("Carlos"));
        voluntarioDAO.guardar(new Voluntario("Ana"));

        String ruta = "jornadas.csv";
        LectorCSV.importarDesdeArchivo(ruta, jornadaDAO, proyectoDAO, voluntarioDAO);

        for (Jornada j : jornadaDAO.obtenerTodas()) {
            System.out.println(j.voluntario.nombre + " sembró " + j.arbolesSembrados + " árboles en " + j.proyecto.nombre);
        }
    }
}
