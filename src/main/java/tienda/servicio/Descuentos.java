package tienda.servicio;

import tienda.modelo.Carrito;
import java.util.List;

public interface Descuentos {
    double calcular(double totalBase, List<Carrito> items);
    String getDescripcion();
}

class DescuentoPorMonto implements Descuentos {
    private double min;
    private double porcentaje;

    public DescuentoPorMonto(double min, double porcentaje) {
        this.min = min;
        this.porcentaje = porcentaje;
    }

    public double calcular(double totalBase, List<Carrito> items) {
        return (totalBase >= min) ? totalBase * (porcentaje / 100) : 0;
    }

    public String getDescripcion() {
        return porcentaje + "% de descuento por compras sobre $" + min;
    }
}

class DescuentoPorCategoria implements Descuentos {
    private String categoria;
    private double porcentaje;

    public DescuentoPorCategoria(String categoria, double porcentaje) {
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    public double calcular(double totalBase, List<Carrito> items) {
        boolean aplica = items.stream().anyMatch(i -> i.getProducto().getCategoria().equalsIgnoreCase(categoria));
        return aplica ? totalBase * (porcentaje / 100) : 0;
    }

    public String getDescripcion() {
        return porcentaje + "% de descuento si llevas productos de " + categoria;
    }
}