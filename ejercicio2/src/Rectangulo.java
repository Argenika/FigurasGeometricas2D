public class Rectangulo extends Figura2D implements FiguraGeometrica {
    private double longitudBase;
    private double getLongitudAltura;

    public double getLongitudBase() {
        return longitudBase;
    }

    public void setLongitudBase(double longitudBase) {
        this.longitudBase = longitudBase;
    }

    public double getGetLongitudAltura() {
        return getLongitudAltura;
    }

    public void setGetLongitudAltura(double getLongitudAltura) {
        this.getLongitudAltura = getLongitudAltura;
    }

    public Rectangulo() {
    }

    public Rectangulo(String nombre, double longitudBase, double getLongitudAltura) {
        super(nombre);
        this.longitudBase = longitudBase;
        this.getLongitudAltura = getLongitudAltura;
    }

    @Override
    public String toString() {
        return "(Rectángulo)"+ super.toString() +
                ", longitudBase: " + longitudBase +
                ", getLongitudAltura: " + getLongitudAltura;
    }
}
