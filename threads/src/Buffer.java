import java.util.ArrayList;
import java.util.Arrays;

public class Buffer {
    private final int arrayLength = 5;
    private ArrayList<Integer> numbers;
    private int count = 0;

    public Buffer() {
        numbers = new ArrayList<>();
    }

    public int get() {
        int value = numbers.remove(0);
        count--;
        return value;
    }

    public void put(int valor) {
        if (count == arrayLength) {
            throw new ArrayIndexOutOfBoundsException();
        }

        numbers.add(valor);
        count++;
    }
}