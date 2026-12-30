
package Claseproducto;

public class MainProducto {

    public static void main(String[] args) {

        // Crear dos objetos con datos diferentes
        ClaseProducto producto1 = new ClaseProducto("P001", "Laptop", 850.00);
        ClaseProducto producto2 = new ClaseProducto("P002", "Teclado", 25.50);

        // Mostrar informacion del primer objeto
        System.out.println("PRODUCTO 1");
        producto1.mostrarInformacion();

        // Mostrar informacion del segundo objeto
        System.out.println("\nPRODUCTO 2");
        producto2.mostrarInformacion();

        // Intentar guardar un dato invalido
        System.out.println("\nPRUEBA DE DATO INVALIDO");
        producto1.setPrecio(-50);

        // Comprobar que el precio original se mantiene
        System.out.println("Precio actual: $" + producto1.getPrecio());
    }
}
