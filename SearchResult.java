public class SearchResult {
    private final int index; // индекс найденного элемента или -1, если не найден
    private final int comparisons; // количество сравнений
    private final long executionTime; // время выполнения в наносекундах

    public SearchResult(int index, int comparisons, long executionTime) {
        this.index = index;
        this.comparisons = comparisons;
        this.executionTime = executionTime;
    }

    public int getIndex() { return index; }
    public int getComparisons() { return comparisons; }
    public long getExecutionTime() { return executionTime; }

    @Override
    public String toString() {
        return "Результаты{" +
                "индекс=" + index +
                ", сравнений=" + comparisons +
                ", затраченное время=" + executionTime + " мс" +
                '}';
    }
}
