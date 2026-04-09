class EmptyTrainException extends Exception {
    public EmptyTrainException(String message) {
        super(message);
    }
}

public class TrainApp {

    // Search method with validation
    public static boolean searchBogie(String[] bogies, String key) throws EmptyTrainException {

        if (bogies.length == 0) {
            throw new EmptyTrainException("Train has no bogies to search.");
        }

        for (String b : bogies) {
            if (b.equals(key)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        String[] bogieIds = {}; // empty array
        String searchId = "BG101";

        try {
            boolean found = searchBogie(bogieIds, searchId);

            if (found) {
                System.out.println("Bogie ID " + searchId + " found.");
            } else {
                System.out.println("Bogie ID " + searchId + " not found.");
            }

        } catch (EmptyTrainException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}