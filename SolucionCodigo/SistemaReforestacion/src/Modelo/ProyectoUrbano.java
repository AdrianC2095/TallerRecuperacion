package Modelo;
public class ProyectoUrbano extends Proyecto {
    public int areasVerdes;

    public ProyectoUrbano(String nombre, String parroquia, String responsable, int metaArboles, int duracionDias, int areasVerdes) {
        super(nombre, parroquia, responsable, metaArboles, duracionDias);
        this.areasVerdes = areasVerdes;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Proyecto Urbano: " + nombre + ", Áreas verdes: " + areasVerdes);
    }
}
