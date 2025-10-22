import java.util.ArrayList;

public class Prueba {
    public static void main(String[] args) {
        ArrayList<Figura2D> figura2DS = new ArrayList<>();
        figura2DS.add(new Circulo("ABC",23 ));
        figura2DS.add(new Rectangulo("CDB", 46,78));
        figura2DS.add(new Triangulo("DEF",48));

        for (Figura2D f: figura2DS){
            System.out.println(f.toString());

        }

    }
}
