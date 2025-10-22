public class Triangulo extends Figura2D implements FiguraGeometrica{
    private double longitudTresLados;

    public double getLongitudTresLados() {
        return longitudTresLados;
    }

    public void setLongitudTresLados(double longitudTresLados) {
        this.longitudTresLados = longitudTresLados;
    }

    public Triangulo() {
    }

    public Triangulo(String nombre, double longitudTresLados) {
        super(nombre);
        this.longitudTresLados = longitudTresLados;
    }

    @Override
    public String toString() {
        return "(Triángulo)" + super.toString() +
        ", longitud de los Tres Lados: " + longitudTresLados;
    }
}
