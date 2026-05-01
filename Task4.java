import java.util.*;

public class Task4 {

    public static <T extends Number & Comparable<T>> void process(List<T> list) {

        Collections.sort(list);

        double sum = 0;
        for (T num : list) {
            sum += num.doubleValue();
        }

        T max = Collections.max(list);

        System.out.println("Sorted List: " + list);
        System.out.println("Sum: " + sum);
        System.out.println("Max: " + max);
    }

    public static void main(String[] args) {
        List<Double> list = Arrays.asList(5.5, 2.2, 9.1, 1.0);
        process(list);
    }
}