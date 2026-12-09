
package refactorizado.ExtractMethod;

public class TiendaInformatica {

    // Datos de la tienda
    private double dineroDisponible;
    private double totalGastado;
    private int puntos;

    // Catalogo de productos
    private String[] productos = {
        "Portatil",
        "Placa base",
        "Raton",
        "Teclado",
        "Monitor"
    };

    // Precios de los productos
    private double[] precios = {
        850, 140, 25, 45, 190
    };

    // Descuentos de cada producto
    private double[] ofertas = {
        0.10, 0, 0.15, 0.10, 0.05
    };

    // Existencias disponibles
    private int[] stock = {
        5, 10, 30, 20, 12
    };

    // Carrito de compra
    private int[] carrito = new int[5];

    // Historial de compras
    private String historial = "";

    // Control de cupones
    private boolean cuponUtilizado = false;

    // Constructor
    public TiendaInformatica(double dineroDisponible) {

        this.dineroDisponible = dineroDisponible;
        this.totalGastado = 0;
        this.puntos = 0;
    }

    // Mostrar productos
    public void mostrarProductos() {

        System.out.println("\n--- CATALOGO DE PRODUCTOS ---");

        for (int i = 0; i < productos.length; i++) {

            System.out.println("\n" + (i + 1) + ". "
                    + productos[i]);

            System.out.println("Precio: "
                    + precios[i] + " euros");

            if (ofertas[i] > 0) {

                System.out.println("Descuento: "
                        + (ofertas[i] * 100) + "%");

                System.out.println("Precio de oferta: "
                        + obtenerPrecioOferta(i) + " euros");
            }

            System.out.println("Stock disponible: "
                    + stock[i]);
        }
    }

    // Calcular precio con oferta
    public double obtenerPrecioOferta(int posicion) {

        return precios[posicion]
                - (precios[posicion] * ofertas[posicion]);
    }

    // Anadir productos al carrito
    public void anadirCarrito(int opcion, int cantidad) {

        int posicion = opcion - 1;

        if (posicion < 0 || posicion >= productos.length) {

            System.out.println("Producto no valido.");
            return;
        }

        if (cantidad <= 0) {

            System.out.println("Cantidad incorrecta.");
            return;
        }

        if (cantidad + carrito[posicion] > stock[posicion]) {

            System.out.println("No hay suficientes unidades.");
            return;
        }

        carrito[posicion] = carrito[posicion] + cantidad;

        System.out.println("Producto anadido correctamente.");
    }

    // Eliminar productos del carrito
    public void eliminarCarrito(int opcion, int cantidad) {

        int posicion = opcion - 1;

        if (posicion < 0 || posicion >= productos.length) {

            System.out.println("Producto no valido.");
            return;
        }

        if (cantidad <= 0 || cantidad > carrito[posicion]) {

            System.out.println("Cantidad incorrecta.");
            return;
        }

        carrito[posicion] = carrito[posicion] - cantidad;

        System.out.println("Producto eliminado del carrito.");
    }

    // Mostrar carrito
    public void mostrarCarrito() {

        double total = 0;
        boolean hayProductos = false;

        System.out.println("\n--- CARRITO DE COMPRA ---");

        for (int i = 0; i < productos.length; i++) {

            if (carrito[i] > 0) {

                hayProductos = true;

                double precio = obtenerPrecioOferta(i);
                double subtotal = precio * carrito[i];

                System.out.println(productos[i]);
                System.out.println("Cantidad: " + carrito[i]);
                System.out.println("Subtotal: "
                        + subtotal + " euros");

                total = total + subtotal;
            }
        }

        if (!hayProductos) {

            System.out.println("El carrito esta vacio.");

        } else {

            System.out.println("Total provisional: "
                    + total + " euros");
        }
    }

    // Calcular subtotal
    public double calcularSubtotal() {

        double subtotal = 0;

        for (int i = 0; i < productos.length; i++) {

            subtotal = subtotal
                    + (obtenerPrecioOferta(i) * carrito[i]);
        }

        return subtotal;
    }

    // Finalizar compra
    public void finalizarCompra(String codigo) {

        double subtotal = calcularSubtotal();

        if (subtotal == 0) {

            System.out.println("El carrito esta vacio.");
            return;
        }

        double descuento = 0;

        // Descuentos por importe
        if (subtotal >= 1000) {

            descuento = 0.10;

        } else if (subtotal >= 500) {

            descuento = 0.05;
        }

        double total = subtotal - (subtotal * descuento);

        // Cupones promocionales
        double descuentoCupon = 0;

        if (codigo.equalsIgnoreCase("PC10")
                && !cuponUtilizado) {

            descuentoCupon = 0.10;

        } else if (codigo.equalsIgnoreCase("BIENVENIDA5")
                && !cuponUtilizado) {

            descuentoCupon = 0.05;

        } else if (!codigo.isEmpty()) {

            System.out.println("Cupon incorrecto o utilizado.");
        }

        double importeCupon = total * descuentoCupon;

        total = total - importeCupon;

        // Mostrar factura
        System.out.println("\n--- FACTURA DE COMPRA ---");

        System.out.println("Subtotal: "
                + subtotal + " euros");

        System.out.println("Descuento automatico: "
                + (descuento * 100) + "%");

        System.out.println("Descuento del cupon: "
                + importeCupon + " euros");

        System.out.println("TOTAL A PAGAR: "
                + total + " euros");

        // Comprobar dinero
        if (total > dineroDisponible) {

            System.out.println("No tienes dinero suficiente.");

            System.out.println("Dinero disponible: "
                    + dineroDisponible + " euros");

            System.out.println("Te faltan: "
                    + (total - dineroDisponible) + " euros");

        } else {

            dineroDisponible = dineroDisponible - total;

            totalGastado = totalGastado + total;

            // Conseguir puntos
            int puntosGanados = (int) (total / 10);

            puntos = puntos + puntosGanados;

            // Actualizar stock e historial
            for (int i = 0; i < productos.length; i++) {

                if (carrito[i] > 0) {

                    stock[i] = stock[i] - carrito[i];

                    historial = historial
                            + productos[i] + " - "
                            + carrito[i] + " unidades\n";
                }
            }

            if (descuentoCupon > 0) {

                cuponUtilizado = true;
            }

            System.out.println("\nCOMPRA REALIZADA CORRECTAMENTE.");

            System.out.println("Dinero restante: "
                    + dineroDisponible + " euros");

            System.out.println("Puntos conseguidos: "
                    + puntosGanados);

            // Vaciar carrito
            for (int i = 0; i < carrito.length; i++) {

                carrito[i] = 0;
            }
        }
    }

    // Consultar dinero
    public void consultarDinero() {

        System.out.println("\n--- INFORMACION ECONOMICA ---");

        System.out.println("Dinero disponible: "
                + dineroDisponible + " euros");

        System.out.println("Total gastado: "
                + totalGastado + " euros");

        System.out.println("Puntos acumulados: " + puntos);
    }

    // Mostrar ofertas
    public void mostrarOfertas() {

        System.out.println("\n--- OFERTAS ESPECIALES ---");

        for (int i = 0; i < productos.length; i++) {

            if (ofertas[i] > 0) {

                System.out.println(productos[i]);

                System.out.println("Descuento: "
                        + (ofertas[i] * 100) + "%");

                System.out.println("Precio final: "
                        + obtenerPrecioOferta(i) + " euros");
            }
        }

        System.out.println("\n--- CUPONES ---");

        if (cuponUtilizado) {

            System.out.println("Ya has utilizado tu cupon.");

        } else {

            System.out.println("PC10: 10% de descuento.");
            System.out.println("BIENVENIDA5: 5% de descuento.");
        }

        System.out.println("\nDescuentos por compras:");
        System.out.println("Desde 500 euros: 5%.");
        System.out.println("Desde 1000 euros: 10%.");
    }

    // Mostrar historial
    public void mostrarHistorial() {

        System.out.println("\n--- HISTORIAL DE COMPRAS ---");

        if (historial.isEmpty()) {

            System.out.println("Todavia no has comprado nada.");

        } else {

            System.out.println(historial);
        }

        System.out.println("Total gastado: "
                + totalGastado + " euros");
    }

    // Consultar puntos
    public void consultarPuntos() {

        System.out.println("\n--- PROGRAMA DE FIDELIDAD ---");

        System.out.println("Puntos acumulados: " + puntos);

        System.out.println("Por cada 10 euros gastados "
                + "consigues 1 punto.");

        if (puntos >= 100) {

            System.out.println("Has conseguido una recompensa.");

        } else {

            System.out.println("Te faltan "
                    + (100 - puntos) + " puntos.");
        }
    }

    // Devolver dinero disponible
    public double getDineroDisponible() {

        return dineroDisponible;
    }

    // Devolver total gastado
    public double getTotalGastado() {

        return totalGastado;
    }

    // Devolver puntos
    public int getPuntos() {

        return puntos;
    }
}

 DESCONTAR EL STOCK
    private void descontarStock(int cantidad) {
        stock -= cantidad;
    }

    // MÉTODO PARA REPONER PRODUCTOS
    public void reponer(int cantidad) {

        if (cantidad <= 0) {
            mostrarMensaje(MENSAJE_CANTIDAD);
        } else {
            aumentarStock(cantidad);
            mostrarMensaje(MENSAJE_REPOSICION);
        }
    }

    // MÉTODO EXTRAÍDO PARA AUMENTAR EL STOCK
    private void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    // MÉTODO EXTRAÍDO PARA MOSTRAR MENSAJES
    private void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    // MÉTODO PARA MOSTRAR INFORMACIÓN
    public String mostrarInformación() {
        return obtenerInformacionProducto();
    }

    // MÉTODO EXTRAÍDO PARA OBTENER LA INFORMACIÓN
    private String obtenerInformacionProducto() {
        return "\nNombre=" + nombre
                + "\nPrecio=" + precio
                + "\nStock=" + stock;
    }
}

