package segundoparcial;

/**
 *
 * @author leona
 */
import exceptions.CarritoVacioException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javafx.collections.ObservableList;
import modelo.Carrito;
import modelo.Producto;

public class GestionTienda {

    private static final String ARCHIVO_PRODUCTOS = "productos.dat";

    public List<Producto> deserializarProductos() throws IOException, ClassNotFoundException {
        List<Producto> productos = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_PRODUCTOS))) {
            productos = (List<Producto>) ois.readObject();
        }

        return productos;
    }

    public void serializarProductos(List<Producto> productos) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_PRODUCTOS))) {
            oos.writeObject(productos);
        }
    }

  public void procesarCompra(Carrito carrito, ObservableList<Producto> listaProductos) throws IOException, ClassNotFoundException, CarritoVacioException {
    if (carrito.estaVacio()) {
        throw new CarritoVacioException("No se puede procesar la compra porque el carrito está vacío");
    }
    
    actualizarStock(carrito, listaProductos);
    generarTicket(carrito);
    serializarProductos(new ArrayList<>(listaProductos));
}

    private void actualizarStock(Carrito carrito, ObservableList<Producto> listaProductos) {
        Map<Producto, Integer> itemsCarrito = carrito.getItems();

        for (Producto productoCarrito : itemsCarrito.keySet()) {
            int cantidadComprada = itemsCarrito.get(productoCarrito);

            for (Producto p : listaProductos) {
                if (p.getNombre().equals(productoCarrito.getNombre())) {
                    int nuevoStock = p.getStock() - cantidadComprada;
                    p.setStock(nuevoStock);
                    break;
                }
            }
        }
    }

    private void generarTicket(Carrito carrito) throws IOException {
        try (FileWriter writer = new FileWriter("ticket.txt")) {
            writer.write("Ticket de compra realizada: \n");

            Map<Producto, Integer> itemsCarrito = carrito.getItems();

            for (Producto producto : itemsCarrito.keySet()) {
                int cantidad = itemsCarrito.get(producto);
                double subtotal = producto.getPrecio() * cantidad;

                writer.write(producto.getNombre() + " - Cantidad: " + cantidad + " - Subtotal: $" + String.format("%.2f", subtotal) + "\n");
            }
            writer.write("\n....\n");
            writer.write("Total: $" + String.format("%.2f", carrito.calcularTotal()) + "\n");
        }
    }
}
