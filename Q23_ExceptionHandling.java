public class Q23_ExceptionHandling {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException exception) {
            System.out.println("Arithmetic error: cannot divide by zero.");
        }

        try {
            int number = Integer.parseInt("abc");
            System.out.println(number);
        } catch (NumberFormatException exception) {
            System.out.println("Number format error: input is not an integer.");
        }

        try {
            int[] values = {1, 2};
            System.out.println(values[5]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Array error: index is outside the array.");
        }
    }
}
