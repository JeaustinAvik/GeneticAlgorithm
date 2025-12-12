import java.util.Random;

public class GeneticAlgorithm {

    Random rand = new Random();

    Individuo[] poblacion;
    int TAM_POBLACION = 850;
    double PROB_CRUZAR = 0.7;
    double PROB_MUTAR = 0.3;
    int GENERACIONES = 200;

    double[] x;
    double[] y;

    public GeneticAlgorithm(double[] x, double[] y) {
        this.x = x;
        this.y = y;
        poblacion = new Individuo[TAM_POBLACION];
    }

    public void inicializarPoblacion() {
        for (int i = 0; i < TAM_POBLACION; i++) {
            double b0 = rand.nextDouble() * 500 - 20;
            double b1 = rand.nextDouble() * 100 - 20;
            poblacion[i] = new Individuo(b0, b1);
        }
    }

    public void evaluarPoblacion() {
        for (Individuo ind : poblacion) {
            ind.fitness = calcularFitness(ind);
        }
    }

    public double calcularFitness(Individuo ind) {
        double suma = 0;
        for (int i = 0; i < x.length; i++) {
            double pred = ind.b0 + ind.b1 * x[i];
            suma += Math.pow(y[i] - pred, 2);
        }
        return suma / x.length;
    }

    public Individuo seleccionarPadre() {
        Individuo a = poblacion[rand.nextInt(TAM_POBLACION)];
        Individuo b = poblacion[rand.nextInt(TAM_POBLACION)];
        return (a.fitness < b.fitness) ? a : b;
    }

    public Individuo[] cruzar(Individuo p1, Individuo p2) {
        if (rand.nextDouble() > PROB_CRUZAR)
            return new Individuo[]{p1.copia(), p2.copia()};

        double hijo1_b0 = p1.b0;
        double hijo1_b1 = p2.b1;

        double hijo2_b0 = p2.b0;
        double hijo2_b1 = p1.b1;

        return new Individuo[]{
                new Individuo(hijo1_b0, hijo1_b1),
                new Individuo(hijo2_b0, hijo2_b1)
        };
    }

    public void mutar(Individuo ind) {
        if (rand.nextDouble() < PROB_MUTAR)
            ind.b0 += rand.nextGaussian();

        if (rand.nextDouble() < PROB_MUTAR)
            ind.b1 += rand.nextGaussian();
    }

    public Individuo obtenerMejor() {
        Individuo mejor = poblacion[0];
        for (Individuo ind : poblacion) {
            if (ind.fitness < mejor.fitness)
                mejor = ind;
        }
        return mejor;
    }

    public Individuo ejecutar() {
        inicializarPoblacion();
        evaluarPoblacion();

        for (int g = 0; g < GENERACIONES; g++) {
            Individuo[] nuevaPob = new Individuo[TAM_POBLACION];
            int idx = 0;

            while (idx < TAM_POBLACION) {
                Individuo p1 = seleccionarPadre();
                Individuo p2 = seleccionarPadre();

                Individuo hijos[] = cruzar(p1, p2);

                mutar(hijos[0]);
                mutar(hijos[1]);

                nuevaPob[idx++] = hijos[0];
                if (idx < TAM_POBLACION)
                    nuevaPob[idx++] = hijos[1];
            }

            poblacion = nuevaPob;
            evaluarPoblacion();
        }

        return obtenerMejor();
    }

    public double predecir(double valorX, Individuo mejor) {
        return mejor.b0 + mejor.b1 * valorX;
    }
}