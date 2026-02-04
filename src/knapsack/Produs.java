package knapsack;

public class Produs implements Comparable<Produs> {
    public int id;
    public int weight;
    public long value;

    public Produs(int id, int weight, long value) {
        this.id = id;
        this.weight = weight;
        this.value = value;
    }

    @Override
    public int compareTo(Produs other) {
        double r1 = (double) this.value / this.weight;
        double r2 = (double) other.value / other.weight;
        return Double.compare(r2, r1);
    }

    @Override
    public String toString() {
        return "Item{id=" + id + ", w=" + weight + ", v=" + value + "}";
    }
}