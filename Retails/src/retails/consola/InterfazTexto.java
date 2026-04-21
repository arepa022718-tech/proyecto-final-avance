package retails.consola;

import retails.dominio.*;
import retails.logica.GestorTienda;

import java.util.*;

public class InterfazTexto {

    private GestorTienda core;
    private Scanner lector = new Scanner(System.in);

    public InterfazTexto(GestorTienda core) {
        this.core = core;
    }

    public void arrancar() {
        while (true) {
            System.out.println("\n1. Ingresar");
            System.out.println("2. Crear cuenta");

            int op = lector.nextInt();
            lector.nextLine();

            if (op == 1) flujoLogin();
            else flujoRegistro();
        }
    }

    private void flujoLogin() {
        System.out.print("Usuario: ");
        String u = lector.nextLine();

        System.out.print("Clave: ");
        String c = lector.nextLine();

        Persona p = core.autenticar(u, c);

        if (p == null) {
            System.out.println("Datos incorrectos");
            return;
        }

        if (p instanceof Administrador) {
            panelAdmin();
        } else {
            panelCliente(p);
        }
    }

    private void flujoRegistro() {
        System.out.print("Nuevo usuario: ");
        String u = lector.nextLine();

        System.out.print("Clave: ");
        String c = lector.nextLine();

        core.registrarNuevo(u, c);
    }

    private void panelCliente(Persona p) {

        BolsaCompras bolsa = new BolsaCompras();

        while (true) {

            System.out.println("\n1. Elegir productos");
            System.out.println("2. Ver bolsa");
            System.out.println("3. Guardar dirección");

            if (!bolsa.sinContenido()) {
                System.out.println("4. Terminar compra");
            }

            System.out.println("0. Salir");

            int op = lector.nextInt();
            lector.nextLine();

            switch (op) {
                case 1 -> seleccionarProducto(bolsa);
                case 2 -> bolsa.imprimir();
                case 3 -> {
                    System.out.print("Dirección: ");
                    p.definirDireccion(lector.nextLine());
                }
                case 4 -> {
                    if (p.getDireccionEntrega() == null) {
                        System.out.println("Debe registrar dirección primero");
                    } else {
                        bolsa.imprimir();
                        System.out.println("Compra realizada ✔");
                        return;
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void seleccionarProducto(BolsaCompras bolsa) {

        Map<String, ArrayList<Item>> data = core.obtenerInventario();
        List<String> claves = new ArrayList<>(data.keySet());

        for (int i = 0; i < claves.size(); i++) {
            System.out.println((i + 1) + ". " + claves.get(i));
        }

        int cat = lector.nextInt();
        lector.nextLine();

        String categoria = claves.get(cat - 1);
        ArrayList<Item> lista = data.get(categoria);

        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }

        int prod = lector.nextInt();
        lector.nextLine();

        Item seleccionado = lista.get(prod - 1);

        if (seleccionado.getStock() == 0) {
            System.out.println("No hay stock. Espere al administrador.");
            return;
        }

        seleccionado.reducirStock();
        bolsa.meter(seleccionado);

        if (seleccionado.getStock() == 0) {
            System.out.println("Producto agotado.");
        }
    }

    private void panelAdmin() {

        while (true) {

            System.out.println("\n=== PANEL ADMIN ===");
            System.out.println("1. Reponer stock");
            System.out.println("0. Salir");

            int op = lector.nextInt();
            lector.nextLine();

            if (op == 1) {

                Map<String, ArrayList<Item>> data = core.obtenerInventario();
                List<String> categorias = new ArrayList<>(data.keySet());

                System.out.println("\nSeleccione categoría:");
                for (int i = 0; i < categorias.size(); i++) {
                    System.out.println((i + 1) + ". " + categorias.get(i));
                }

                int cat = lector.nextInt();
                lector.nextLine();

                String categoriaElegida = categorias.get(cat - 1);
                ArrayList<Item> lista = data.get(categoriaElegida);

                System.out.println("\nProductos en " + categoriaElegida + ":");
                for (int i = 0; i < lista.size(); i++) {
                    Item item = lista.get(i);
                    System.out.println((i + 1) + ". " + item);
                }

                int prod = lector.nextInt();
                lector.nextLine();

                Item seleccionado = lista.get(prod - 1);

                System.out.print("Cantidad a agregar: ");
                int cantidad = lector.nextInt();
                lector.nextLine();

                core.aumentarStockProducto(categoriaElegida, prod - 1, cantidad);

                System.out.println("Stock actualizado ✔");
                System.out.println("Nuevo stock: " + seleccionado.getStock());

            } else {
                return;
            }
        }
    }
}