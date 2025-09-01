import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Producto {
    private String descripcion;
    private int codigo;

    public Producto(int codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto producto = (Producto) o;
        return codigo == producto.codigo;
    }
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
    public String toString() {
        return "Producto{" +
                "codigo=" + codigo +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
