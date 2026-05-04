public class SearchAlgorithms {
    public static SearchResult linearSearch(int[] arr, int target) {

    int comparisons = 0;
    for (int i = 0; i < arr.length; i++) {
        comparisons++;
        if (arr[i] == target) {
            return new SearchResult(i, comparisons, 0);
        }
    }
    return new SearchResult(-1, comparisons, 0);
  }
  public static SearchResult linearSearchWithBarrier(int[] arr, int target) {
      int comparisons = 0;
      int last = arr[arr.length - 1];
      arr[arr.length - 1] = target;

      int i = 0;
      while (arr[i] != target) {
          comparisons++;
          i++;
      }

      arr[arr.length - 1] = last;
      return new SearchResult((i < arr.length - 1) ? i : -1, comparisons, 0);
  }
  public static SearchResult binarySearch(int[] arr, int target) {

      int comparisons = 0;
      int left = 0, right = arr.length - 1;

      while (left <= right) {
          comparisons++;
          int mid = left + (right - left) / 2;
          if (arr[mid] == target) {
              return new SearchResult(mid, comparisons, 0);
          }
          if (arr[mid] < target) left = mid + 1;
          else right = mid - 1;
      }
      return new SearchResult(-1, comparisons, 0);
  }
}
