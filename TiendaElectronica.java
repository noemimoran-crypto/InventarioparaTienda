package InventarioparaTienda.src.com.clases;

public class TiendaElectronica {
    // Atributo
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    // Constructor
    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    // Método para agregar un producto al inventario
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto '" + producto.getNombre() + "' agregado con éxito.");
    }

    // Método para mostrar todos los productos disponibles
    public void mostrarProductosDisponibles() {
        if (listaDeProductos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("\n=== INVENTARIO DE LA TIENDA ===");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }

    // Método para buscar un producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null; // Si no lo encuentra
    }}