import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class DataSaver {
    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        boolean done = false;

        while (!done) {
            String firstName = SafeInput.getNonZeroLenString("Enter first name: ");
            String lastName = SafeInput.getNonZeroLenString("Enter last name: ");

            int idNum = SafeInput.getRangedInt("Enter ID number (1-999999): ", 1, 999999);
            String idFormatted = String.format("%06d", idNum);

            String email = SafeInput.getNonZeroLenString("Enter email: ");
            int birthYear = SafeInput.getRangedInt("Enter year of birth: ", 1000, 9999);

            String record = firstName + ", " + lastName + ", " + idFormatted + ", " + email + ", " + birthYear;
            records.add(record);

            done = !SafeInput.getYNConfirm("Add another record? (Y/N)");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter output file name (with .csv): ");

        try (FileWriter writer = new FileWriter("src/" + fileName)) {
            for (String rec : records) {
                writer.write(rec + "\n");
            }
            System.out.println("Data saved successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}