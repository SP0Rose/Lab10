import java.util.Scanner;

public class InputHelper {
    public static String getNonZeroLenString(Scanner scan, String prompt) {
        String s;
        boolean valid = false;
        System.out.println(prompt);

        do {
            s = scan.nextLine();
            if (s.length() > 0) {
                valid = true;
            } else {
                System.out.println("Error: Please try again. You entered a String of length 0.");
            }
        } while (!valid);

        return s;
    }

    public static int getInt(Scanner scan, String prompt) {
        int x = 0;
        boolean valid = false;
        System.out.println(prompt);

        do {
            if (scan.hasNextInt()) {
                x = scan.nextInt();
                if (x > 0) {
                    valid = true;
                } else {
                    System.out.println("Error: Please try again. You can't enter a negative age.");
                }
            } else {
                System.out.println("Error: Please try again. You must enter an integer value.");
            }
            scan.nextLine();
        } while (!valid);

        return x;
    }

    public static double getDouble(Scanner scan, String prompt) {
        double w = 0;
        boolean valid = false;
        System.out.println(prompt);

        do {
            if (scan.hasNextDouble()) {
                w = scan.nextDouble();
                valid = true;
            } else {
                System.out.println("Error: Please try again. It may not be a letter.");
            }
            scan.nextLine();
        } while (!valid);

        return w;
    }

    public static int getRangedInt(Scanner scan, String prompt, int lowNumber, int highNumber) {
        int a = 0;
        boolean valid = false;
        System.out.println(prompt);

        do {
            if (scan.hasNextInt()) {
                a = scan.nextInt();
                if (a > highNumber || a < lowNumber) {
                    System.out.println("Error: Please try again. It must be within the values of " + lowNumber + " and " + highNumber + ".");
                } else {
                    valid = true;
                }
            } else {
                System.out.println("Error: Please try again. You must enter an integer value.");
            }
            scan.nextLine();
        } while (!valid);

        return a;
    }

    public static double getRangedDouble(Scanner scan, String prompt) {
        double e = 0;
        boolean valid = false;
        System.out.println(prompt);

        do {
            if (scan.hasNextDouble()) {
                e = scan.nextDouble();
                if (e > 7.58 && e < 840) {
                    valid = true;
                } else {
                    System.out.println("Error: Please try again. It must be within the values of 7.58 and 840.");
                }
            } else {
                System.out.println("Error: Please try again. You must enter an integer value.");
            }
            scan.nextLine();
        } while (!valid);

        return e;
    }

    public static int getPositiveNonZeroInt(Scanner scan, String prompt) {
        int c = 0;
        boolean valid = false;
        System.out.println(prompt);

        do {
            if (scan.hasNextInt()) {
                c = scan.nextInt();
                if (c < 1) {
                    System.out.println("Error. Please try again. It should be above 0.");
                } else {
                    valid = true;
                }
            } else {
                System.out.println("Error: Please try again. You must enter an integer value.");
            }
            scan.nextLine();
        } while (!valid);

        return c;
    }

    public static String getYNConfirm(Scanner scan, String prompt) {
        String n;
        boolean valid = false;
        System.out.println(prompt);

        do {
            n = scan.nextLine();
            if (n.equalsIgnoreCase("Y")){
                n = "Yes";
                valid = true;
            } else if (n.equalsIgnoreCase("N")) {
                n = "No";
                valid = true;
            } else {
                System.out.println("Error: Please try again. You must enter either Y or N.");
            }
        } while (!valid);

        return n;
    }

    public static String getRegExString(Scanner scan, String prompt, String regexPattern) {
        String k;
        boolean valid = false;
        System.out.println(prompt);

        do {
            k = scan.nextLine();
            if (k.matches(regexPattern)){
                valid = true;
            } else {
                System.out.println("Error: Your input must match the specified pattern.");
            }
        } while (!valid);

        return k;
    }
}