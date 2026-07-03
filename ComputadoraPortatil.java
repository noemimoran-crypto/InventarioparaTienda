package InventarioparaTienda.src.com.clases;



public class ComputadoraPortatil extends ProductoElectrodomestico {
    
    private String marca;
    private int memoriaRam;
    private String numeroSerie;


    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRam, String numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroSerie = numeroSerie;
    }

    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); 
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRam + " GB");
        System.out.println("Numero de Serie: " + numeroSerie);
        System.out.println("-----------------------------------");
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
}

