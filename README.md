# proyecto-equipo-01: [TIENDA INFORMÁTICA]
El proyecto consiste en la gestión de una tienda de informática, permitiendo consultar un catálogo de cinco productos, añadir y eliminar productos del carrito, consultar su contenido, finalizar compras y comprobar el dinero disponible. También incluye un sistema de ofertas y descuentos mediante cupones. Como condiciones, no se podrán añadir al carrito productos que no estén disponibles, no se podrá comprar si no hay dinero suficiente y se comprobará que las cantidades y los precios sean válidos.

## Integrantes del equipo
* **Eduardo** - Líder de Git
* **Candela** - Refactorización Java
* **Lucía** - Desarrollo Web
* **Erika** - Pruebas y Documentación
## Mejoras realizadas en el código (Antes y Después)
### **Antes** ###
* ### Código Original ###

     -Class:
```java
package original;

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
```

·
-Main:
·

```java

package original;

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

    public static void main(String[] args) throws IOException {

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(System.in));

        // Crear tienda con 3000 euros
        TiendaInformatica tienda =
                new TiendaInformatica(3000);

        int opcion;
        int producto;
        int cantidad;
        String codigo;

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

                    System.out.print("\nProducto que quieres eliminar: ");

                    producto = leerNumero(entrada);

                    System.out.print("Cantidad que quieres eliminar: ");

                    cantidad = leerNumero(entrada);

                    tienda.eliminarCarrito(producto, cantidad);

                    break;

                case 4:

                    tienda.mostrarCarrito();

                    break;

                case 5:

                    tienda.mostrarCarrito();

                    System.out.println("\nIntroduce un cupon promocional.");
                    System.out.println("Si no tienes ninguno, pulsa ENTER.");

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

                    System.out.println("\nGracias por visitar nuestra tienda.");

                    System.out.println("Total gastado: "
                            + tienda.getTotalGastado() + " euros");

                    System.out.println("Dinero restante: "
                            + tienda.getDineroDisponible() + " euros");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");

                    break;
            }

        } while (opcion != 0);
    }
}
```

### **Después** ###

* ### Método 1 de refactorización de código Java (cambiar nombres): ###

    -Class:
    
```java
package refactorizado.rename;
public class Producto {
   // ATRIBUTOS
   private String nombreProducto;
   private double precioProducto;
   private int cantidadStock;
   // CONSTRUCTOR VACÍO
   public Producto() {
       this.nombreProducto = "";
       this.precioProducto = 0;
       this.cantidadStock = 0;
   }
   // CONSTRUCTOR
   public Producto(String nombreProducto, double precioProducto,
                   int cantidadStock) {
       this.nombreProducto = nombreProducto;
       if (precioProducto >= 0) {
           this.precioProducto = precioProducto;
       } else {
           this.precioProducto = 0;
       }
       this.cantidadStock = cantidadStock;
   }
   // GETTERS Y SETTERS
   public String getNombreProducto() {
       return nombreProducto;
   }
   public void setNombreProducto(String nombreProducto) {
       this.nombreProducto = nombreProducto;
   }
   public double getPrecioProducto() {
       return precioProducto;
   }
   public void setPrecioProducto(double precioProducto) {
       this.precioProducto = precioProducto;
   }
   public int getCantidadStock() {
       return cantidadStock;
   }
   public void setCantidadStock(int cantidadStock) {
       this.cantidadStock = cantidadStock;
   }
   // MÉTODO PARA VENDER PRODUCTOS
   public void realizarVenta(int cantidad) {
       if (cantidad <= 0) {
           System.out.println("La cantidad debe ser positiva.");
       } else if (cantidad > cantidadStock) {
           System.out.println("No hay suficiente stock.");
       } else {
           cantidadStock -= cantidad;
           System.out.println("Venta realizada correctamente.");
       }
   }
   // MÉTODO PARA REPONER PRODUCTOS
   public void reponerStock(int cantidad) {
       if (cantidad <= 0) {
           System.out.println("La cantidad debe ser positiva.");
       } else {
           cantidadStock += cantidad;
           System.out.println("Stock repuesto correctamente.");
       }
   }
   // MÉTODO PARA MOSTRAR INFORMACIÓN
   public String obtenerInformacion() {
       return "\nNombre=" + nombreProducto
               + "\nPrecio=" + precioProducto
               + "\nStock=" + cantidadStock;
   }
}

```

·
    -Main:
·
```java
package refactorizado.rename;
public class ProductoMain {
   public static void main(String[] args) {
       // CREAMOS OBJETO
       Producto producto1 = new Producto("Portátil", 750, 10);
       // MOSTRAR INFORMACIÓN INICIAL
       System.out.println("INFORMACIÓN INICIAL");
       System.out.println(producto1.obtenerInformacion());
       // VENDER PRODUCTOS
       System.out.println("\n--- VENDER ---");
       producto1.realizarVenta(3);
       // MOSTRAR INFORMACIÓN DESPUÉS DE VENDER
       System.out.println(producto1.obtenerInformacion());
       // REPONER PRODUCTOS
       System.out.println("\n--- REPONER ---");
       producto1.reponerStock(5);
       // MOSTRAR INFORMACIÓN FINAL
       System.out.println(producto1.obtenerInformacion());
       // PROBAR UNA VENTA CON MÁS STOCK DEL DISPONIBLE
       System.out.println("\n--- PROBAMOS UNA VENTA CON MÁS STOCK DEL DISPONIBLE ---");
       producto1.realizarVenta(20);
       System.out.println("\nINFORMACIÓN FINAL");
       System.out.println(producto1.obtenerInformacion());
   }
}
```

* ### Método 2 de refactorización de código Java (crear constantes): ###

    -Class:
```java
package refactorizado.ExtractConstant;
public class Producto {
   // CONSTANTES
   private static final String NOMBRE_INICIAL = "";
   private static final double PRECIO_INICIAL = 0;
   private static final int STOCK_INICIAL = 0;
   private static final String MENSAJE_CANTIDAD = "La cantidad debe ser positiva.";
   private static final String MENSAJE_STOCK = "No hay suficiente stock.";
   private static final String MENSAJE_VENTA = "Venta realizada correctamente.";
   private static final String MENSAJE_REPOSICION = "Stock repuesto correctamente.";
   // ATRIBUTOS
   private String nombre;
   private double precio;
   private int stock;
   // CONSTRUCTOR VACÍO
   public Producto() {
       this.nombre = NOMBRE_INICIAL;
       this.precio = PRECIO_INICIAL;
       this.stock = STOCK_INICIAL;
   }
   // CONSTRUCTOR
   public Producto(String nombre, double precio, int stock) {
       this.nombre = nombre;
       if (precio >= 0) {
           this.precio = precio;
       } else {
           this.precio = PRECIO_INICIAL;
       }
       this.stock = stock;
   }
   // GETTERS Y SETTERS
   public String getNombre() {
       return nombre;
   }
   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
   public double getPrecio() {
       return precio;
   }
   public void setPrecio(double precio) {
       this.precio = precio;
   }
   public int getStock() {
       return stock;
   }
   public void setStock(int stock) {
       this.stock = stock;
   }
   // MÉTODO PARA VENDER PRODUCTOS
   public void vender(int cantidad) {
       if (cantidad <= 0) {
           System.out.println(MENSAJE_CANTIDAD);
       } else if (cantidad > stock) {
           System.out.println(MENSAJE_STOCK);
       } else {
           stock -= cantidad;
           System.out.println(MENSAJE_VENTA);
       }
   }
   // MÉTODO PARA REPONER PRODUCTOS
   public void reponer(int cantidad) {
       if (cantidad <= 0) {
           System.out.println(MENSAJE_CANTIDAD);
       } else {
           stock += cantidad;
           System.out.println(MENSAJE_REPOSICION);
       }
   }
   // MÉTODO PARA MOSTRAR INFORMACIÓN
   public String mostrarInformación() {
       return "\nNombre=" + nombre
               + "\nPrecio=" + precio
               + "\nStock=" + stock;
   }
}
```
·
    -Main:
·
```java
package refactorizado.ExtractConstant;
public class Mainproducto {
   // CONSTANTES
   private static final String NOMBRE_PRODUCTO = "Portátil";
   private static final double PRECIO_PRODUCTO = 750;
   private static final int STOCK_PRODUCTO = 10;
   private static final int CANTIDAD_VENDER = 3;
   private static final int CANTIDAD_REPONER = 5;
   private static final int VENTA_EXCESIVA = 20;
   public static void main(String[] args) {
       // CREAMOS OBJETO
       Producto p1 = new Producto(
               NOMBRE_PRODUCTO,
               PRECIO_PRODUCTO,
               STOCK_PRODUCTO
       );
       // MOSTRAR INFORMACIÓN INICIAL
       System.out.println("INFORMACIÓN INICIAL");
       System.out.println(p1.mostrarInformación());
       // VENDER PRODUCTOS
       System.out.println("\n--- VENDER ---");
       p1.vender(CANTIDAD_VENDER);
       // MOSTRAR INFORMACIÓN DESPUÉS DE VENDER
       System.out.println(p1.mostrarInformación());
       // REPONER PRODUCTOS
       System.out.println("\n--- REPONER ---");
       p1.reponer(CANTIDAD_REPONER);
       // MOSTRAR INFORMACIÓN FINAL
       System.out.println(p1.mostrarInformación());
       // PROBAR UNA VENTA CON MÁS STOCK DEL DISPONIBLE
       System.out.println("\n--- PROBAMOS UNA VENTA CON MÁS STOCK DEL DISPONIBLE ---");
       p1.vender(VENTA_EXCESIVA);
       System.out.println("INFORMACIÓN FINAL");
       System.out.println(p1.mostrarInformación());
   }
}
```

* ### Método 3 de refactorización de código Java (dividir métodos): ###

    -Class:
```java
package refactorizado.ExtractMethod;
public class Producto {
   // CONSTANTES
   private static final String NOMBRE_INICIAL = "";
   private static final double PRECIO_INICIAL = 0;
   private static final int STOCK_INICIAL = 0;
   private static final String MENSAJE_CANTIDAD = "La cantidad debe ser positiva.";
   private static final String MENSAJE_STOCK = "No hay suficiente stock.";
   private static final String MENSAJE_VENTA = "Venta realizada correctamente.";
   private static final String MENSAJE_REPOSICION = "Stock repuesto correctamente.";
   // ATRIBUTOS
   private String nombre;
   private double precio;
   private int stock;
   // CONSTRUCTOR VACÍO
   public Producto() {
       this.nombre = NOMBRE_INICIAL;
       this.precio = PRECIO_INICIAL;
       this.stock = STOCK_INICIAL;
   }
   // CONSTRUCTOR
   public Producto(String nombre, double precio, int stock) {
       this.nombre = nombre;
       if (precio >= 0) {
           this.precio = precio;
       } else {
           this.precio = PRECIO_INICIAL;
       }
       this.stock = stock;
   }
   // GETTERS Y SETTERS
   public String getNombre() {
       return nombre;
   }
   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
   public double getPrecio() {
       return precio;
   }
   public void setPrecio(double precio) {
       this.precio = precio;
   }
   public int getStock() {
       return stock;
   }
   public void setStock(int stock) {
       this.stock = stock;
   }
   // MÉTODO PARA VENDER PRODUCTOS
   public void vender(int cantidad) {
       if (cantidad <= 0) {
           mostrarMensaje(MENSAJE_CANTIDAD);
       } else if (cantidad > stock) {
           mostrarMensaje(MENSAJE_STOCK);
       } else {
           descontarStock(cantidad);
           mostrarMensaje(MENSAJE_VENTA);
       }
   }
   // MÉTODO EXTRAÍDO PARA DESCONTAR EL STOCK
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
```
·
    -Main:
·
```java
package refactorizado.ExtractMethod;
public class Mainproducto {
   // CONSTANTES
   private static final String NOMBRE_PRODUCTO = "Portátil";
   private static final double PRECIO_PRODUCTO = 750;
   private static final int STOCK_PRODUCTO = 10;
   private static final int CANTIDAD_VENDER = 3;
   private static final int CANTIDAD_REPONER = 5;
   private static final int VENTA_EXCESIVA = 20;
   public static void main(String[] args) {
       Producto p1 = crearProducto();
       mostrarInformacionInicial(p1);
       realizarVenta(p1);
       realizarReposicion(p1);
       probarVentaExcesiva(p1);
   }
   // MÉTODO EXTRAÍDO PARA CREAR EL PRODUCTO
   public static Producto crearProducto() {
       return new Producto(NOMBRE_PRODUCTO, PRECIO_PRODUCTO, STOCK_PRODUCTO);
   }
   // MÉTODO EXTRAÍDO PARA MOSTRAR INFORMACIÓN INICIAL
   public static void mostrarInformacionInicial(Producto p1) {
       System.out.println("INFORMACIÓN INICIAL");
       System.out.println(p1.mostrarInformación());
   }
   // MÉTODO EXTRAÍDO PARA REALIZAR UNA VENTA
   public static void realizarVenta(Producto p1) {
       System.out.println("\n--- VENDER ---");
       p1.vender(CANTIDAD_VENDER);
       System.out.println(p1.mostrarInformación());
   }
   // MÉTODO EXTRAÍDO PARA REALIZAR UNA REPOSICIÓN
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
```

* Rename: hemos cambiado los nombres de algunas variables y métodos para que sean más claros y fáciles de entender.

* Extract Constant: hemos creado constantes para guardar valores y mensajes que se utilizan varias veces en el programa.

* Extract Method: hemos dividido partes del código en métodos más pequeños para que esté mejor organizado y sea más fácil de mantener.
## Evidencia del trabajo en equipo (Git Log)
![EvidenciaGitOneLine](/home/erika/Documentos/IAC/1ºDAW/ENT/T04/img/gitlogOneline.png)
