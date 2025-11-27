/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Leonardo Manuel Tolaba
 */
import exceptions.StockInsuficienteException;
import java.util.HashMap;
import java.util.Map;

public class Carrito {
    
    private Map<Producto, Integer> items;
    
    public Carrito() {
        this.items = new HashMap<>();
    }
    
    public void agregarProducto(Producto producto, int cantidad) throws StockInsuficienteException{
        
        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente para realizar la compra del prod");
        }
        if (items.containsKey(producto)) {
            items.put(producto, items.get(producto) + cantidad);
        } else {
            items.put(producto, cantidad);
        }
    }
    
    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<Producto, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrecio() * entry.getValue();
        }
        return total;
    }
    
    public Map<Producto, Integer> getItems() {
        return items;
    }
    
    public void limpiar() {
        items.clear();
    }
    
    public boolean estaVacio() {
        return items.isEmpty();
    }
    
    public String obtenerLineaCarrito(Producto producto) {
        int cantidad = items.get(producto);
        return producto.getNombre() + " ---- " + cantidad;
    }
}