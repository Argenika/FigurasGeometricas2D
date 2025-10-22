public class Circulo extends Figura2D implements FiguraGeometrica{
    private double radio;

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public Circulo() {
    }

    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public String toString() {
        return "(Círculo)"+ super.toString() +
                ", radio: " + radio;
    }

    public double calcularPerimetro(){
    double perimetro = 2*Math.PI*radio;
        return perimetro;
    }

}
