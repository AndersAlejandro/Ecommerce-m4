package tienda.servicio;

import tienda.modelo.*;
import tienda.excepcion.CantidadInvalida;
import java.util.*;
import java.util.stream.Collectors;

public class TiendaServicio {
    private List<Producto> catalogo = new ArrayList<>();
    private List<Carrito> carrito = new ArrayList<>();
    private List<Descuentos> reglas = new ArrayList<>();
    private List<Orden> historialOrdenes = new ArrayList<>();

    public TiendaServicio() {
        reglas.add(new DescuentoPorMonto(500, 10));
        reglas.add(new DescuentoPorCategoria("Tecnologia", 5));
    }

    public boolean crearProducto(Producto p) {
    	
    	if (p.getId() <= 0 || p.getPrecio() <= 0) {
            return false; 
        }
    	
        boolean existe = catalogo.stream().anyMatch(prod -> prod.getId() == p.getId());
        
        if (existe) {
            return false;
        }
        
        catalogo.add(p);
        return true;
    }

    public void eliminarProducto(int id) { catalogo.removeIf(p -> p.getId() == id); }

    public void editarProducto(int id, String nuevoNombre, String nuevaCat, double nuevoPrecio) {
        for (Producto p : catalogo) {
            if (p.getId() == id) {
                p.setNombre(nuevoNombre);
                p.setCategoria(nuevaCat);
                p.setPrecio(nuevoPrecio);
                break;
            }
        }
    }

    public List<Producto> listarOrdenadosPorNombre() {
        return catalogo.stream()
                .sorted(Comparator.comparing(Producto::getNombre))
                .collect(Collectors.toList());
    }

    public List<Producto> listarOrdenadosPorPrecio() {
        return catalogo.stream()
                .sorted(Comparator.comparing(Producto::getPrecio))
                .collect(Collectors.toList());
    }

    public List<Producto> buscar(String criterio) {
        String c = criterio.toLowerCase();
        return catalogo.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(c) || 
                             p.getCategoria().toLowerCase().contains(c))
                .collect(Collectors.toList());
    }

    public void agregarAlCarrito(int id, int cant) throws CantidadInvalida {
        if (cant <= 0) throw new CantidadInvalida("Error: La cantidad debe ser mayor a 0");
        
        Producto p = catalogo.stream()
                .filter(prod -> prod.getId() == id)
                .findFirst()
                .orElse(null);
                
        if (p == null) throw new CantidadInvalida("Error: El ID del producto no existe");
        
        carrito.add(new Carrito(p, cant));
    }

    public void quitarDelCarrito(int id) {
        carrito.removeIf(i -> i.getProducto().getId() == id);
    }

    public double calcularTotalBase() {
        return carrito.stream().mapToDouble(Carrito::getSubtotal).sum();
    }

 
    public void confirmarCompra(Orden nuevaOrden) {
        if (nuevaOrden == null) return;
        
        historialOrdenes.add(nuevaOrden);
        
        vaciarCarrito();
    }

    public void vaciarCarrito() { 
    	carrito.clear(); 
    	}

    public List<Carrito> getCarrito() { 
    	return carrito; 
    	}
    
    public List<Descuentos> getReglas() { 
    	return reglas; 
    	}
    
    public List<Orden> getHistorialOrdenes() { 
    	return historialOrdenes; 
    	}
}