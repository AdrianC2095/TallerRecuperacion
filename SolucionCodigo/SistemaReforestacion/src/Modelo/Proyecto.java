package Modelo;

public abstract class Proyecto {

    public String nombre;
    public String parroquia;
    public String responsable;
    public int metaArboles;
    public int duracionDias;
    public int arbolesSembrados;

    public Proyecto(String nombre, String parroquia, String responsable, int metaArboles, int duracionDias) {
        this.nombre = nombre;
        this.parroquia = parroquia;
        this.responsable = responsable;
        this.metaArboles = metaArboles;
        this.duracionDias = duracionDias;
        this.arbolesSembrados = 0;
    }

    public void registrarArboles(int cantidad) {
        arbolesSembrados += cantidad;
    }

    public double calcularAvance() {
        return (arbolesSembrados * 100.0) / metaArboles;
    }

    public abstract void mostrarDetalles();
}
