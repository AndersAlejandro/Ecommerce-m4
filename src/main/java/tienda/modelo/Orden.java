package tienda.modelo;

import java.util.List;
import java.util.ArrayList;

public class Orden {
    private List<Carrito> items;
    private double totalBase;
    private double totalFinal;

    public Orden(List<Carrito> items, double totalBase, double totalFinal) {
        this.items = new ArrayList<>(items);
        this.totalBase = totalBase;
        this.totalFinal = totalFinal;
    }

    @Override
    public String toString() {
    	int totalProductos = items.stream()
                .mapToInt(Carrito::getCantidad)
                .sum();
        return "Orden Generada Total de Productos: " + totalProductos + " | Total Base: $" + totalBase + " | Total Final: $" + totalFinal;
    }
}