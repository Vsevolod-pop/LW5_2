import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int[] SIZES = {20, 500, 1000, 3000, 5000, 10000};
    private static final int ITERATIONS = 100;

    public static void main(String[] args) throws IOException {
        FileWriter csvWriter  = new FileWriter("results.csv");
        csvWriter.append("Size").append(",").append("Algorithm").append(",").append("Time(ns)").append(",").append("Comparisons").append("\n");
        csvWriter.flush();

        for (int size : SIZES) {
            int[] arr = ArrayGenerator.generateRandomArray(size);
            ArrayGenerator.sortArray(arr); // для бинарного поиска
            for (String algo : new String[]{"linear", "linearWithBarrier", "binary"}) {
              for (int k = 0; k < 10; k++) {
                    int target = arr[randInt(0, arr.length)]; // случайный искомый элемент
                    SearchResult result = PerformanceTester.testAlgorithm(algo, arr, target);
              } 
            }
            for (String algo : new String[]{"linear", "linearWithBarrier", "binary"}) {
                List<Long> times = new ArrayList<>();
                List<Integer> comparisons = new ArrayList<>();
                List<SearchResult> result_1 = new ArrayList<>();
                List<SearchResult> result_none = new ArrayList<>();

                for (int i = 0; i < ITERATIONS; i++) {
                    int target = arr[randInt(0, arr.length)]; // случайный искомый элемент
                    SearchResult result = PerformanceTester.testAlgorithm(algo, arr, target);
                    times.add(result.getExecutionTime());
                    comparisons.add(result.getComparisons());
                    for (int j = 0; j < 2; j++){
                      if (j == 0){
                        SearchResult result1 = PerformanceTester.testAlgorithm(algo, arr, -1);
                        result_none.add(result1);
                      }
                      else{
                        SearchResult result1 = PerformanceTester.testAlgorithm(algo, arr, arr[0]);
                        result_1.add(result1);
                      }
                    }
                }

                double avgTime;
                long sum = 0;
                for (long i : times){
                  sum += i;
                }
                avgTime = (double) sum / 100;
                double avgComparisons;
                sum = 0;
                for (long i : comparisons){
                  sum += i;
                }
                avgComparisons = (double) sum / 100;

                csvWriter.append(String.valueOf(size)).append(",").append(String.valueOf(algo)).append(",").append(String.valueOf(avgTime)).append(",").append(String.valueOf(avgComparisons)).append("\n");
                csvWriter.flush();
              }
        }
        try {
            SimpleGraphBuilder.buildCharts();
            System.out.println("Графики построены и сохранены:");
            System.out.println("- time_graph.png (время выполнения)");
            System.out.println("- comparisons_graph.png (количество сравнений)");
        } catch (IOException e) {
            System.err.println("Ошибка при построении графиков: " + e.getMessage());
        }
        csvWriter.close();
        System.out.println("Результаты сохранены в results.csv");
    }

    private static int randInt(int min, int max) {
        return (int) (Math.random() * (max - min) + min);
    }
}
