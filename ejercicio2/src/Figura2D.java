import java.util.ArrayList;

public class Figura2D implements FiguraGeometrica {
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Figura2D() {
    }

    public Figura2D(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Figura2D: " +
                "nombre: " + nombre;
    }

    public interface FiguraGeometrica {
        static double calcularPerimetro() {
            double perimento = 0;
            System.out.println("Calculando perimetro...");
            return perimento;
        }
    }
}



