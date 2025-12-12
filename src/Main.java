public class Main {
    public static void main(String[] args) {

        DataSet ds = new DataSet();

        GeneticAlgorithm ga = new GeneticAlgorithm(ds.getX(), ds.getY());

        Individuo mejor = ga.ejecutar();

        System.out.println("\n Mejor individuo encontrado: \n");
        System.out.println("b0 = " + mejor.b0);
        System.out.println("b1 = " + mejor.b1);

       // System.out.println("Fitnes = "+ ga.calcularFitness(mejor));
        

        System.out.println("\nPredicciones:\n");
        for (double valor : ds.getZ()) {
            double pred = ga.predecir(valor, mejor);
            System.out.println("Para X = " + valor + " → Y ≈ " + pred);
        }
    }
}