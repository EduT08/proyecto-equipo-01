
package refactorizado.ExtractMethod;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainTiendaInformatica {

    // Metodo para leer numeros enteros
    public static int leerNumero(BufferedReader entrada)
            throws IOException {

        int numero = -1;
        boolean correcto = false;

        while (!correcto) {
            try {
                numero = Integer.parseInt(entrada.readLine());
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido:");
            }
        }

        return numero;
    }

    // Mostrar menu
    public static void mostrarMenu() {

        System.out.println("\n================================");
        System.out.println("       TIENDA DE INFORMATICA");
        System.out.println("================================");
        System.out.println("1. Ver catalogo de productos");
        System.out.println("2. Anadir producto al carrito");
        System.out.println("3. Eliminar producto del carrito");
        System.out.println("4. Consultar carrito");
        System.out.println("5. Finalizar compra");
        System.out.println("6. Consultar dinero disponible");
        System.out.println("7. Consultar ofertas y descuentos");
        System.out.println("0. Salir");
        System.out.println("================================");
        System.out.print("Selecciona una opcion: ");
    }

    // Anadir producto al carrito
    public static void anadirProducto(
            TiendaInformatica tienda,
            BufferedReader entrada) throws IOException {

        tienda.mostrarProductos();

        System.out.print("\nNumero del producto: ");
        int producto = leerNumero(entrada);

        System.out.print("Cantidad: ");
        int cantidad = leerNumero(entrada);

        tienda.anadirCarrito(producto, cantidad);
    }

    // Eliminar producto del carrito
    public static void eliminarProducto(
            TiendaInformatica tienda,
            BufferedReader entrada) throws IOException {

        tienda.mostrarCarrito();

        System.out.print("\nProducto que quieres eliminar: ");
        int producto = leerNumero(entrada);

        System.out.print("Cantidad que quieres eliminar: ");
        int cantidad = leerNumero(entrada);

        tienda.eliminarCarrito(producto, cantidad);
    }

    // Procesar las opciones del menu
    public static void procesarOpcion(
            int opcion,
            TiendaInformatica tienda,
            BufferedReader entrada) throws IOException {

        String codigo;

        switch (opcion) {

            case 1:
                tienda.mostrarProductos();
                break;

            case 2:
                anadirProducto(tienda, entrada);
                break;

            case 3:
                eliminarProducto(tienda, entrada);
                break;

            case 4:
                tienda.mostrarCarrito();
                break;

            case 5:
                tienda.mostrarCarrito();

                System.out.println(
                        "\nIntroduce un cupon promocional.");
                System.out.println(
                        "Si no tienes ninguno, pulsa ENTER.");

                codigo = entrada.readLine();

                tienda.finalizarCompra(codigo);
                break;

            case 6:
                tienda.consultarDinero();
                break;

            case 7:
                tienda.mostrarOfertas();
                break;

            case 0:
                finalizarPrograma(tienda);
                break;

            default:
                System.out.println("Opcion incorrecta.");
                break;
        }
    }

    // Finalizar programa
    public static void finalizarPrograma(
            TiendaInformatica tienda) {

        System.out.println(
                "\nGracias por visitar nuestra tienda.");

        System.out.println("Total gastado: "
                + tienda.getTotalGastado() + " euros");

        System.out.println("Dinero restante: "
                + tienda.getDineroDisponible() + " euros");
    }

    // Metodo principal
    public static void main(String[] args) throws IOException {

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(System.in));

        TiendaInformatica tienda =
                new TiendaInformatica(3000);

        int opcion;

        do {
            mostrarMenu();

            opcion = leerNumero(entrada);

            procesarOpcion(opcion, tienda, entrada);

        } while (opcion != 0);
    }
}
    public static void realizarReposicion(Producto p1) {
        System.out.println("\n--- REPONER ---");
        p1.reponer(CANTIDAD_REPONER);
        System.out.println(p1.mostrarInformación());
    }

    // MÉTODO EXTRAÍDO PARA PROBAR UNA VENTA EXCESIVA
    public static void probarVentaExcesiva(Producto p1) {
        System.out.println("\n--- PROBAMOS UNA VENTA CON MÁS STOCK DEL DISPONIBLE ---");
        p1.vender(VENTA_EXCESIVA);

        System.out.println("INFORMACIÓN FINAL");
        System.out.println(p1.mostrarInformación());
    }
}

