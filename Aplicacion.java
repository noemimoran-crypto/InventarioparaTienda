package InventarioparaTienda.src.com.clases;

public class Aplicacion {
//realizar una venta 
    public void realizarVenta(String nombre, int cantidadAVender) {
        ProductoElectrodomestico producto = buscarProducto(nombre);

        if (producto == null) {
            System.out.println("Error: El producto '" + nombre + "' no existe en el inventario.");
            return;
        }

        if (producto.getCantidadDisponible() >= cantidadAVender) {
            int nuevaCantidad = producto.getCantidadDisponible() - cantidadAVender;
            producto.setCantidadDisponible(nuevaCantidad);
            System.out.println("Venta exitosa: Se vendieron " + cantidadAVender + " unidades de " + nombre + ".");
        } else {
            System.out.println("Producto Agotado " + nombre + ". Stock actual: " + producto.getCantidadDisponible());
        }
    }
}