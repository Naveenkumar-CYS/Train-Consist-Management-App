import java.util.Arrays;

public class TrainApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Array of bogie names
        String[] bogies = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        // Sort using Arrays.sort()
        Arrays.sort(bogies);

        // Display sorted array
        System.out.println("Sorted Bogie Names: " + Arrays.toString(bogies));
    }
}