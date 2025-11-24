import java.util.Scanner;

public class SafeInput {
    private static Scanner pipe = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String retString;
        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static boolean getYNConfirm(String prompt) {
        String resp;
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            resp = pipe.nextLine().trim().toUpperCase();
            if (resp.equals("Y")) return true;
            if (resp.equals("N")) return false;
        }
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int result = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt + " (" + low + "-" + high + "): ");
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                pipe.nextLine();  // clear buffer
                if (result >= low && result <= high)
                    valid = true;
            } else {
                pipe.nextLine(); // clear buffer
            }
        }

        return result;
    }
}
