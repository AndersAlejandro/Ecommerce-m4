# Sistema de E-Commerce - Módulo 4

Este proyecto es una aplicación de consola en Java que simula una tienda virtual con perfiles de Administrador y Usuario.

## Tecnologías Utilizadas
* **Java 21**
* **Maven**
* **JUnit 5**
* **Git**

## Funcionalidades Principales
* **Perfil Administrador:** Gestión de productos (CRUD), listado ordenado y búsqueda.
* **Perfil Usuario:** Catálogo de productos, gestión de carrito de compras y aplicación de descuentos automáticos.
* **Historial de Ventas:** Uso de la clase `Orden` para persistir los datos de las compras en memoria.

## Estructura del Proyecto
* `tienda.modelo`: Clases de dominio (Producto, Carrito, Orden).
* `tienda.servicio`: Lógica de negocio y reglas de descuento.
* `tienda.excepcion`: Manejo de errores personalizados.
* `tienda.main`: Interfaz de usuario por consola.
## Reporte de Pruebas Unitarias (JUnit 5)

Se han ejecutado pruebas automatizadas para validar los componentes críticos del sistema, obteniendo una cobertura exitosa en los siguientes escenarios:
1. **Cálculo de Totales (`testCalculoTotalBase`)**
   - Validación: Se confirmó que el sistema suma correctamente los productos multiplicados por su cantidad, asegurando la precisión financiera del carrito.

2. **Validación de Reglas de Negocio (`testDescuentoPorMonto`)**
   - Validación: Se verificó que el motor de descuentos identifica correctamente cuándo aplicar el 10% de rebaja basado en los umbrales de precio definidos.

3. **Seguridad y Robustez (`testExcepcionCantidadInvalida`)**
   - Validación: Se comprobó que el sistema lanza y gestiona correctamente la excepción personalizada `CantidadInvalida` cuando se intentan ingresar valores erróneos (0 o negativos), evitando estados inconsistentes en la memoria.

## Instalación y Ejecución
1. Clonar el repositorio.
2. Importar como **Existing Maven Project** en Eclipse.
3. Ejecutar la clase `Main.java` como *Java Application*.


Github: https://github.com/AndersAlejandro/Ecommerce-m4
Anders Mamani - Estudiante Java Full Stack