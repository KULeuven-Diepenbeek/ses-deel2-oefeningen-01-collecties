import java.util.Iterator;
import java.util.NoSuchElementException;

class IntRangeIterator implements Iterator<Integer> {

    private final int high;
    private int current;

    IntRangeIterator(int low, int high) {
        this.current = low;
        this.high = high;
    }


    @Override
    public boolean hasNext() {
        return current <= high;
    }

    @Override
    public Integer next() {
        if (!hasNext()) throw new NoSuchElementException();
        return current++;
    }
}

public class IntRange implements Iterable<Integer> {

    private final int low, high;

    public IntRange(int low, int high) {
        this.low = low;
        this.high = high;
    }


    @Override
    public Iterator<Integer> iterator() {
        return new IntRangeIterator(low, high);
    }
}
