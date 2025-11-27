package controllers;

/**
 *
 * @author Leonardo Manuel Tolaba
 */

import exceptions.CarritoVacioException;
import exceptions.StockInsuficienteException;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.Carrito;
import modelo.Producto;
import segundoparcial.GestionTienda;

public class Controller implements Initializable{
    
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, Integer> colStock;
    @FXML
    private TextField txtCantidad;
    @FXML
    private Button btnAgregar;
    @FXML
    private ListView<String> listaCarrito;
    @FXML
    private Button btnConfirmar;
    @FXML
    private Label lblMensaje;
    
    private GestionTienda gestionTienda;
    private Carrito carrito;
    private ObservableList<Producto> listaProductos;
    private ObservableList<String> itemsCarrito;
    
    @Override
    public void initialize(URL url, ResourceBundle rb){
        gestionTienda = new GestionTienda();
        carrito = new Carrito();
        
        listaProductos = FXCollections.observableArrayList();
        itemsCarrito = FXCollections.observableArrayList();
        
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        
        listaCarrito.setItems(itemsCarrito);
        
        cargarProductos();
    }
    
    private void cargarProductos() {
        try {
            listaProductos.addAll(gestionTienda.deserializarProductos());
            tablaProductos.setItems(listaProductos);
            lblMensaje.setText("");
        } catch (IOException e) {
            lblMensaje.setText("Error al leer el archivo : " + e.getMessage());
        } catch (ClassNotFoundException e) {
            lblMensaje.setText("Error! la clase Producto no fue encontrada");
        }
    }
    
    @FXML
    private void agregarAlCarrito() {
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        
        if (productoSeleccionado == null) {
            lblMensaje.setText("Debe seleccionar un prodcto!");
            return;
        }
        
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText());
        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese una cantidad valida");
            return;
        }
        
        if (cantidad <= 0) {
            lblMensaje.setText("La cantidad de productos debe ser mayor a 0");
            return;
        }
        try {
                    carrito.agregarProducto(productoSeleccionado, cantidad);
        actualizarVistaCarrito();
        txtCantidad.clear();
        lblMensaje.setText("Producto agregado al carrito !");
        } catch (StockInsuficienteException e) {
            lblMensaje.setText(e.getMessage());
        }

    }
    
    @FXML
    private void confirmarCompra() {
        try {
            gestionTienda.procesarCompra(carrito, listaProductos);
            lblMensaje.setText("Compra exitosa! Ticket generado !!!");
            carrito.limpiar();
            actualizarVistaCarrito();
            tablaProductos.refresh();
        } catch (CarritoVacioException e ){
            lblMensaje.setText(e.getMessage());
        } 
        
        catch (IOException e) {
            lblMensaje.setText("Error al procesar compra: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            lblMensaje.setText("Error en la clase al procesar compra");
        }
    }
    
    private void actualizarVistaCarrito() {
        itemsCarrito.clear();
        for (Producto p : carrito.getItems().keySet()) {
            itemsCarrito.add(carrito.obtenerLineaCarrito(p));
        }
    }
}