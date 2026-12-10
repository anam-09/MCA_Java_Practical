import java.util.Scanner;

public class Q13_SwapOverloading {
    public static int[] swap(int first, int second) {
        return new int[]{second, first};
    }

    public static float[] swap(float first, float second) {
        return new float[]{second, first};
    }

    public static char[] swap(char first, char second) {
        return new char[]{second, first};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int[] integers = swap(scanner.nextInt(), scanner.nextInt());
        System.out.println("After swap: " + integers[0] + ", " + integers[1]);
        System.out.print("Enter two floats: ");
        float[] floats = swap(scanner.nextFloat(), scanner.nextFloat());
        System.out.println("After swap: " + floats[0] + ", " + floats[1]);
        System.out.print("Enter two characters: ");
        char[] characters = swap(scanner.next().charAt(0), scanner.next().charAt(0));
        System.out.println("After swap: " + characters[0] + ", " + characters[1]);
        System.out.println("Java passes arguments by value, so swapped values are returned.");
        scanner.close();
    }
}
