public class Individuo {
    double b0;
    double b1;
    double fitness;

    public Individuo(double b0, double b1) {
        this.b0 = b0;
        this.b1 = b1;
    }

    public Individuo copia() {
        Individuo c = new Individuo(this.b0, this.b1);
        c.fitness = this.fitness;
        return c;
    }
}
