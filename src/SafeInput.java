import java.util.Scanner;

public class SafeInput {
    private static Scanner pipe = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String retString = "";
        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int result = 0;
        boolean done = false;

        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                pipe.nextLine();
                if (result >= low && result <= high) {
                    done = true;
                } else {
                    System.out.println("Error: input is out of range!");
                }
            } else {
                System.out.println("Error: invalid integer!");
                pipe.nextLine();
            }
        } while (!done);
        return result;
    }

    public static boolean getYNConfirm(String prompt) {
        String response;
        do {
            System.out.print(prompt);
            response = pipe.nextLine().trim().toUpperCase();
        } while (!response.equals("Y") && !response.equals("N"));
        return response.equals("Y");
    }
}