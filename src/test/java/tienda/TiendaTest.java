package tienda;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import tienda.modelo.Producto;
import tienda.excepcion.CantidadInvalida;
import tienda.servicio.TiendaServicio;

public class TiendaTest {

    @Test
    void testCalculoTotalBase() throws CantidadInvalida {
    	TiendaServicio ts = new TiendaServicio();
        ts.crearProducto(new Producto(1, "A", "X", 100));
        ts.agregarAlCarrito(1, 2);
        assertEquals(200.0, ts.calcularTotalBase());
    }

    @Test
    void testExcepcionCantidadInvalida() {
    	TiendaServicio ts = new TiendaServicio();
        assertThrows(CantidadInvalida.class, () -> ts.agregarAlCarrito(1, 0));
    }

    @Test
    void testDescuentoPorMonto() throws CantidadInvalida {
    	TiendaServicio ts = new TiendaServicio();
        ts.crearProducto(new Producto(1, "Laptop", "Tecnologia", 60000));
        ts.agregarAlCarrito(1, 1);
        double totalBase = ts.calcularTotalBase();
        double descuento = ts.getReglas().get(0).calcular(totalBase, ts.getCarrito());
        assertTrue(descuento > 0);
    }
}