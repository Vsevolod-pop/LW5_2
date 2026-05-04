
public class PerformanceTester {

    public static SearchResult testAlgorithm(String algoName, int[] arr, int target) {
        long startTime = System.nanoTime();
        SearchResult result = null;

        switch (algoName) {
          case "linear":
              result = SearchAlgorithms.linearSearch(arr, target);
              break;
          case "linearWithBarrier":
              result = SearchAlgorithms.linearSearchWithBarrier(arr, target);
              break;
          case "binary":
              result = SearchAlgorithms.binarySearch(arr, target);
              break;
        }
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;
        return new SearchResult(result.getIndex(),result.getComparisons(), executionTime);
      }


}
