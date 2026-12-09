public class Main {
    public static void main(String[] args) {
        // 1. Crear un ordenador con cada uno de los tres constructores
        Ordenador ord1 = new Ordenador("Lenovo", "ThinkPad X1", 8);
        Ordenador ord2 = new Ordenador("HP", "Pavilion");
        Ordenador ord3 = new Ordenador();

        System.out.println(ord1);
        System.out.println(ord2);
        System.out.println(ord3);

        // 2. Prueba con Monitor (línea errónea ya borrada para que compile)
        Monitor mon = new Monitor(24);
        System.out.println(mon);

    }
}
