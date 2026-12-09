public class Monitor {
    private int pulgadas;

    public Monitor(int pulgadas) {
        this.pulgadas = pulgadas;
    }

    public int getPulgadas() {
        return pulgadas;
    }

    @Override
    public String toString() {
        return "Monitor de " + pulgadas + " pulgadas";
    }
}
