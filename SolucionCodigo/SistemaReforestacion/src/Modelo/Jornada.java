package Modelo;
public class Jornada {
    public Proyecto proyecto;
    public Voluntario voluntario;
    public int arbolesSembrados;

    public Jornada(Proyecto proyecto, Voluntario voluntario, int arbolesSembrados) {
        this.proyecto = proyecto;
        this.voluntario = voluntario;
        this.arbolesSembrados = arbolesSembrados;

        proyecto.registrarArboles(arbolesSembrados);
        voluntario.agregarJornada(this);
    }
}
