import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Q18_CountStringOccurrences {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text to find in Myfile.txt: ");
        String searchText = scanner.nextLine();
        int occurrences = 0;

        if (searchText.isEmpty()) {
            System.out.println("Search text cannot be empty.");
            scanner.close();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("Myfile.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int position = 0;
                while ((position = line.indexOf(searchText, position)) != -1) {
                    occurrences++;
                    position += searchText.length();
                }
            }
            System.out.println("Occurrences: " + occurrences);
        } catch (IOException exception) {
            System.out.println("Could not read Myfile.txt: " + exception.getMessage());
        } finally {
            scanner.close();
        }
    }
}
