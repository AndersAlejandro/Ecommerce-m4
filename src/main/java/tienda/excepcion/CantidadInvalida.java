package tienda.excepcion;

public class CantidadInvalida extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CantidadInvalida(String mensaje) {
        super(mensaje);
    }
}