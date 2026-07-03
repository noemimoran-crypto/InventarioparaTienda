package InventarioparaTienda.src.com.clases;

public class Main {
    public static void main(String[] args) {
        System.out.println("- PRUEBA DE INVENTARIO DE TIENDA -");

      
        Televisor tv = new Televisor("Smart TV OLED", 1200.99, 15, 65, "4K Ultra HD");
        System.out.println("Informacion del Televisor:");
        tv.mostrarInfo();

        
        ComputadoraPortatil laptop = new ComputadoraPortatil("ZenBook Pro", 1450.50, 8, "ASUS", 16, "SN-ASUS98765");
        System.out.println("Informacion de la Computadora Portatil:");
        laptop.mostrarInfo();

        
        System.out.println("Modificando stock de la laptop ");
        laptop.setCantidadDisponible(20); // Actualiza la cantidad
        
        System.out.println("Informacion actualizada de la Computadora Portatil:");
        laptop.mostrarInfo();
    }
}
