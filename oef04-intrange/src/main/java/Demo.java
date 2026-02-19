public class Demo {

    public static void main() {
        IntRange range = new IntRange(3, 6);
        for (int x : range) {
            IO.println(x);
        }
        // Uitvoer:
        // 3
        // 4
        // 5
        // 6
    }
}
