package tienda.main;

import tienda.modelo.*;
import tienda.servicio.*;
import tienda.excepcion.CantidadInvalida;
import java.util.Scanner;

public class Main {
    private static TiendaServicio service = new TiendaServicio();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n--- SISTEMA E-COMMERCE CLI ---");
            System.out.println("1. PERFIL ADMINISTRADOR");
            System.out.println("2. PERFIL USUARIO");
            System.out.println("0. SALIR");
            System.out.print("Seleccione una opción: ");
            op = sc.nextInt();
            switch (op) {
                case 1 -> menuAdmin();
                case 2 -> menuUsuario();
            }
        } while (op != 0);
    }

    private static void menuAdmin() {
        System.out.println("\n--- PANEL ADMINISTRADOR ---");
        System.out.println("1. Listar Productos (A-Z)");
        System.out.println("2. Buscar Producto (Nombre/Categoría)");
        System.out.println("3. Crear Producto");
        System.out.println("4. Editar Producto");
        System.out.println("5. Eliminar Producto");
        System.out.println("6. Historial de Ventas");
        System.out.println("0. Volver");
        int op = sc.nextInt();

        switch (op) {
            case 1 -> service.listarOrdenadosPorNombre().forEach(System.out::println);
            case 2 -> {
                System.out.print("Ingrese texto de búsqueda: ");
                String criterio = sc.next();
                service.buscar(criterio).forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("ID único: "); 
                int id = sc.nextInt();
                
                sc.nextLine(); 
                
                System.out.print("Nombre: "); 
                String n = sc.nextLine(); 
                
                System.out.print("Categoría: "); 
                String c = sc.nextLine();
                
                System.out.print("Precio: "); 
                double p = sc.nextDouble();
                
                Producto nuevo = new Producto(id, n, c, p);
                if (service.crearProducto(nuevo)) {
                    System.out.println("¡Éxito! Producto creado.");
                } else {
                    System.out.println("ERROR: Verifique que el ID no exista y que tanto el ID como el Precio sean mayores a 0.");
                }
            }
            case 4 -> {
                System.out.print("ID del producto a editar: "); 
                int id = sc.nextInt();
                sc.nextLine();
                
                System.out.print("Nuevo Nombre: "); 
                String n = sc.nextLine();
                
                System.out.print("Nueva Categoría: "); 
                String c = sc.nextLine();
                
                System.out.print("Nuevo Precio: "); 
                double p = sc.nextDouble();
                
                service.editarProducto(id, n, c, p);
                System.out.println("Producto actualizado.");
            }
            case 5 -> {
                System.out.print("ID a eliminar: "); 
                int id = sc.nextInt();
                
                System.out.print("¿Está seguro? (s/n): ");
                if (sc.next().equalsIgnoreCase("s")) {
                    service.eliminarProducto(id);
                    System.out.println("Producto eliminado.");
                }
            }
            case 6 -> {
                System.out.println("--- HISTORIAL DE VENTAS ---");
                if(service.getHistorialOrdenes().isEmpty()) 
                	System.out.println("No hay ventas aún.");
                else service.getHistorialOrdenes().forEach(System.out::println);
            }
        }
    }

    private static void menuUsuario() {
        System.out.println("\n--- TIENDA VIRTUAL ---");
        System.out.println("1. Listar Catálogo");
        System.out.println("2. Buscar Producto");
        System.out.println("3. Agregar al Carrito");
        System.out.println("4. Quitar del Carrito");
        System.out.println("5. Ver Mi Carrito");
        System.out.println("6. Ver Descuentos Vigentes");
        System.out.println("7. FINALIZAR COMPRA");
        System.out.println("0. Volver");
        int op = sc.nextInt();

        try {
            switch (op) {
                case 1 -> service.listarOrdenadosPorNombre().forEach(System.out::println);
                case 2 -> {
                    System.out.print("Buscar: ");
                    String criterio = sc.next();
                    service.buscar(criterio).forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("ID Producto: "); int id = sc.nextInt();
                    System.out.print("Cantidad: "); int cant = sc.nextInt();
                    service.agregarAlCarrito(id, cant);
                    System.out.println("Agregado.");
                }
                case 4 -> {
                    System.out.print("ID Producto a quitar: "); int id = sc.nextInt();
                    service.quitarDelCarrito(id);
                    System.out.println("Producto removido.");
                }
                case 5 -> {
                    System.out.println("\n--- TU CARRITO ---");
                    service.getCarrito().forEach(i -> 
                        System.out.printf("- %s | Cant: %d | Subtotal: $%.2f%n", 
                        i.getProducto().getNombre(), i.getCantidad(), i.getSubtotal()));
                    System.out.printf("TOTAL BASE: $%.2f%n", service.calcularTotalBase());
                }
                case 6 -> {
                    System.out.println("\n--- REGLAS DE DESCUENTO ---");
                    service.getReglas().forEach(r -> System.out.println("* " + r.getDescripcion()));
                }
                case 7 -> confirmarCompra();
            }
        } catch (CantidadInvalida e) {
            System.err.println(e.getMessage());
        }
    }

    private static void confirmarCompra() {
        if (service.getCarrito().isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de comprar.");
            return;
        }

        double base = service.calcularTotalBase();
        double descTotal = 0;

        System.out.println("\n--- RESUMEN DE COMPRA ---");
        for (Descuentos r : service.getReglas()) {
            double d = r.calcular(base, service.getCarrito());
            if (d > 0) {
                System.out.printf("Descuento Aplicado: %s (-$%.2f)%n", r.getDescripcion(), d);
                descTotal += d;
            }
        }

        double totalFinal = base - descTotal;
        System.out.printf("TOTAL BASE:  $%.2f%n", base);
        System.out.printf("DESCUENTOS: -$%.2f%n", descTotal);
        System.out.printf("TOTAL FINAL: $%.2f%n", totalFinal);

        System.out.print("\n¿Confirmar pago? (s/n): ");
        if (sc.next().equalsIgnoreCase("s")) {
            
            Orden nuevaOrden = new Orden(service.getCarrito(), base, totalFinal);
                        
            service.confirmarCompra(nuevaOrden);
            
            System.out.println("\n--- COMPROBANTE DE VENTA ---");
            System.out.println("\n" + nuevaOrden); 
            System.out.println("¡Compra realizada con éxito! Gracias por su preferencia.");
        }
    }
}