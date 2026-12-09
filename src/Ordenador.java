public class Ordenador {
    private String marca;
    private String modelo;
    private Procesador procesador; // Composición: un Ordenador TIENE un Procesador

    // Constructor principal
    public Ordenador(String marca, String modelo, int nucleos) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = new Procesador(nucleos);
    }

    // Constructor con 4 núcleos por defecto usando this(...)
    public Ordenador(String marca, String modelo) {
        this(marca, modelo, 4);
    }

    // Constructor sin parámetros usando this(...)
    public Ordenador() {
        this("Desconocida", "Desconocido");
    }

    @Override
    public String toString() {
        return "Ordenador: " + marca + " " + modelo + " | Procesador: " + procesador.getNucleos() + " núcleos";
    }
}
