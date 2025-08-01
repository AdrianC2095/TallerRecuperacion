package Modelo;
public class ProyectoRibereno extends Proyecto {
    public int numeroRios;

    public ProyectoRibereno(String nombre, String parroquia, String responsable, int metaArboles, int duracionDias, int numeroRios) {
        super(nombre, parroquia, responsable, metaArboles, duracionDias);
        this.numeroRios = numeroRios;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Proyecto Ribereño: " + nombre + ", Ríos: " + numeroRios);
    }
}
