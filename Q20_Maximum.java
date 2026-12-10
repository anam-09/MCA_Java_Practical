public class Q20_Maximum {
    public static <T extends Comparable<T>> T findMaximum(T first, T second, T third) {
        T maximum = first;
        if (second.compareTo(maximum) > 0) maximum = second;
        if (third.compareTo(maximum) > 0) maximum = third;
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println("Maximum integer: " + findMaximum(10, 35, 20));
        System.out.println("Maximum decimal: " + findMaximum(4.5, 2.1, 8.7));
        System.out.println("Maximum string: " + findMaximum("Apple", "Orange", "Banana"));
    }
}
