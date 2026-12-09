
package refactorizado.ExtractConstant;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainTiendaInformatica {

    // Constantes
    private static final double DINERO_INICIAL = 3000;
    private static final String SEPARADOR =
            "================================";
    private static final int OPCION_SALIR = 0;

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

    public static void main(String[] args) throws IOException {

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(System.in));

        TiendaInformatica tienda =
                new TiendaInformatica(DINERO_INICIAL);

        int opcion;
        int producto;
        int cantidad;
        String codigo;

        do {
            System.out.println("\n" + SEPARADOR);
            System.out.println("       TIENDA DE INFORMATICA");
            System.out.println(SEPARADOR);
            System.out.println("1. Ver catalogo de productos");
            System.out.println("2. Anadir producto al carrito");
            System.out.println("3. Eliminar producto del carrito");
            System.out.println("4. Consultar carrito");
            System.out.println("5. Finalizar compra");
            System.out.println("6. Consultar dinero disponible");
            System.out.println("7. Consultar ofertas y descuentos");
            System.out.println(OPCION_SALIR + ". Salir");
            System.out.println(SEPARADOR);
            System.out.print("Selecciona una opcion: ");

            opcion = leerNumero(entrada);

            switch (opcion) {

                case 1:
                    tienda.mostrarProductos();
                    break;

                case 2:
                    tienda.mostrarProductos();

                    System.out.print("\nNumero del producto: ");
                    producto = leerNumero(entrada);

                    System.out.print("Cantidad: ");
                    cantidad = leerNumero(entrada);

                    tienda.anadirCarrito(producto, cantidad);
                    break;

                case 3:
                    tienda.mostrarCarrito();

                    System.out.print(
                            "\nProducto que quieres eliminar: ");
                    producto = leerNumero(entrada);

                    System.out.print(
                            "Cantidad que quieres eliminar: ");
                    cantidad = leerNumero(entrada);

                    tienda.eliminarCarrito(producto, cantidad);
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

                case OPCION_SALIR:
                    System.out.println(
                            "\nGracias por visitar nuestra tienda.");
                    System.out.println("Total gastado: "
                            + tienda.getTotalGastado() + " euros");
                    System.out.println("Dinero restante: "
                            + tienda.getDineroDisponible() + " euros");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }

        } while (opcion != OPCION_SALIR);
    }
}
