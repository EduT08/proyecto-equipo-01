
package refactorizado.rename;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainTiendaInformatica {

    // Metodo para leer numeros enteros
    public static int leerEntero(BufferedReader lector)
            throws IOException {

        int numero = -1;
        boolean correcto = false;

        while (!correcto) {
            try {
                numero = Integer.parseInt(lector.readLine());
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido:");
            }
        }

        return numero;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader lector = new BufferedReader(
                new InputStreamReader(System.in));

        TiendaInformatica tiendaInformatica =
                new TiendaInformatica(3000);

        int opcionMenu;
        int numeroProducto;
        int cantidadProducto;
        String codigoCupon;

        do {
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

            opcionMenu = leerEntero(lector);

            switch (opcionMenu) {

                case 1:
                    tiendaInformatica.mostrarProductos();
                    break;

                case 2:
                    tiendaInformatica.mostrarProductos();

                    System.out.print("\nNumero del producto: ");
                    numeroProducto = leerEntero(lector);

                    System.out.print("Cantidad: ");
                    cantidadProducto = leerEntero(lector);

                    tiendaInformatica.anadirCarrito(
                            numeroProducto, cantidadProducto);
                    break;

                case 3:
                    tiendaInformatica.mostrarCarrito();

                    System.out.print(
                            "\nProducto que quieres eliminar: ");
                    numeroProducto = leerEntero(lector);

                    System.out.print(
                            "Cantidad que quieres eliminar: ");
                    cantidadProducto = leerEntero(lector);

                    tiendaInformatica.eliminarCarrito(
                            numeroProducto, cantidadProducto);
                    break;

                case 4:
                    tiendaInformatica.mostrarCarrito();
                    break;

                case 5:
                    tiendaInformatica.mostrarCarrito();

                    System.out.println(
                            "\nIntroduce un cupon promocional.");
                    System.out.println(
                            "Si no tienes ninguno, pulsa ENTER.");

                    codigoCupon = lector.readLine();

                    tiendaInformatica.finalizarCompra(codigoCupon);
                    break;

                case 6:
                    tiendaInformatica.consultarDinero();
                    break;

                case 7:
                    tiendaInformatica.mostrarOfertas();
                    break;

                case 0:
                    System.out.println(
                            "\nGracias por visitar nuestra tienda.");
                    System.out.println("Total gastado: "
                            + tiendaInformatica.getTotalGastado()
                            + " euros");
                    System.out.println("Dinero restante: "
                            + tiendaInformatica.getDineroDisponible()
                            + " euros");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }

        } while (opcionMenu != 0);
    }
}
