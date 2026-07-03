package InventarioparaTienda.src.com.clases;

public class Televisor extends ProductoElectrodomestico {
   
    private int tamanoPantalla;
    private String resolucion;

  
    public Televisor(String nombre, int precio, int cantidadDisponible, int tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    // Sobrescritura del método para añadir detalles específicos
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); 
        System.out.println("Tamaño de Pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Resolución: " + resolucion);
        System.out.println("-----------------------------------");
    }

    // Getters y Setters específicos
    public int getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(int tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }
}
