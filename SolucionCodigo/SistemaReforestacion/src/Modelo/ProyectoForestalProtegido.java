package Modelo;
public class ProyectoForestalProtegido extends Proyecto {
    public double hectareas;

    public ProyectoForestalProtegido(String nombre, String parroquia, String responsable, int metaArboles, int duracionDias, double hectareas) {
        super(nombre, parroquia, responsable, metaArboles, duracionDias);
        this.hectareas = hectareas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Proyecto Forestal Protegido: " + nombre + ", Hectáreas: " + hectareas);
    }
}
