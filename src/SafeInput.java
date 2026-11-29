
import java.util.Scanner;

public class SafeInput {

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        while (true) {
            System.out.print(prompt + ": ");
            String response = pipe.nextLine();

            if (response.matches(regEx)) {
                return response;
            }

            System.out.println("Input does not match the required format. Try again.");
        }
    }

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" +prompt + ": ");
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        if (low > high) {
            throw new IllegalArgumentException("low must not be bigger than  high");
        }

        while (true) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt()) {
                int value = pipe.nextInt();
                pipe.nextLine();

                if (value >= low && value <= high) {
                    return value;
                }

                System.out.println("Out of range. Try again.");
            } else {
                pipe.nextLine();
                System.out.println("Invalid input: put an integer.");
            }
        }
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String answer = pipe.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}
