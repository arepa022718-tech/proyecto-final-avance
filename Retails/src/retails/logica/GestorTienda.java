package retails.logica;

import retails.dominio.*;
import java.util.*;

public class GestorTienda {

    private HashMap<String, Persona> baseUsuarios = new HashMap<>();
    private HashMap<String, ArrayList<Item>> inventario = new HashMap<>();

    public void cargarDatosIniciales() {

        baseUsuarios.put("Admin", new Administrador("Admin", "Admin123"));

        inventario.put("Limpieza", new ArrayList<>(Arrays.asList(
                new Item("Detergente", 12000),
                new Item("Cloro", 8000),
                new Item("Jabón", 5000),
                new Item("Esponja", 3000),
                new Item("Ambientador", 9000)
        )));

        inventario.put("Comida", new ArrayList<>(Arrays.asList(
                new Item("Arroz", 4000),
                new Item("Pollo", 15000),
                new Item("Leche", 3500),
                new Item("Pan", 2500),
                new Item("Huevos", 12000)
        )));

        inventario.put("Tecnologia", new ArrayList<>(Arrays.asList(
                new Item("Mouse", 25000),
                new Item("Teclado", 50000),
                new Item("Audifonos", 30000),
                new Item("USB", 20000),
                new Item("Cargador", 40000)
        )));
    }

    public Persona autenticar(String nombre, String clave) {
        Persona p = baseUsuarios.get(nombre);
        if (p != null && p.getClave().equals(clave)) return p;
        return null;
    }

    public void registrarNuevo(String nombre, String clave) {
        baseUsuarios.put(nombre, new Persona(nombre, clave));
    }

    public Map<String, ArrayList<Item>> obtenerInventario() {
        return inventario;
    }

    public void aumentarStockProducto(String categoria, int index, int cantidad) {
        ArrayList<Item> lista = inventario.get(categoria);

        if (lista == null || index < 0 || index >= lista.size()) return;

        lista.get(index).aumentarStock(cantidad);
    }
}