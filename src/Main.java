import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Set<Producto> productos = new HashSet<>();
        productos.add(new Producto(1, "Teclado"));
        productos.add(new Producto(2, "Mouse"));
        productos.add(new Producto(3, "Monitor"));
        productos.add(new Producto(1, "Teclado duplicado"));
        productos.add(new Producto(2, "Mouse duplicado"));

        // 4. Recorrer el set e imprimir los productos
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}