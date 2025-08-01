package Modelo;
public class ProyectoRuralAgricola extends Proyecto {
    public double hectareas;
    public String propietario;

    public ProyectoRuralAgricola(String nombre, String parroquia, String responsable, int metaArboles, int duracionDias, double hectareas, String propietario) {
        super(nombre, parroquia, responsable, metaArboles, duracionDias);
        this.hectareas = hectareas;
        this.propietario = propietario;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Proyecto Rural Agrícola: " + nombre + ", Hectáreas: " + hectareas + ", Propietario: " + propietario);
    }
}
