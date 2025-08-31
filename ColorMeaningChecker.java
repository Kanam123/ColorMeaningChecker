import java.util.Scanner;

public class ColorMeaningChecker {
    // ANSI color codes for colorful output (optional)
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLACK = "\u001B[30m";
    public static final String WHITE = "\u001B[37m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter a color name (Red, Blue, Green, Yellow, Black, White): ");
            String color = sc.nextLine().trim().toLowerCase();

            switch (color) {
                case "red":
                    System.out.println(RED + "Red → Passion, Energy, Confidence" + RESET);
                    break;
                case "blue":
                    System.out.println(BLUE + "Blue → Calmness, Trust, Intelligence" + RESET);
                    break;
                case "green":
                    System.out.println(GREEN + "Green → Growth, Balance, Harmony" + RESET);
                    break;
                case "yellow":
                    System.out.println(YELLOW + "Yellow → Happiness, Optimism, Creativity" + RESET);
                    break;
                case "black":
                    System.out.println(BLACK + "Black → Power, Mystery, Elegance" + RESET);
                    break;
                case "white":
                    System.out.println(WHITE + "White → Purity, Simplicity, Peace" + RESET);
                    break;
                default:
                    System.out.println("Sorry, meaning not found for this color.");
            }

            System.out.print("Do you want to check another color? (yes/no): ");
            choice = sc.nextLine().trim().toLowerCase();
        } while (choice.equals("yes"));

        System.out.println("Thank you for using Color Meaning Checker!");
        sc.close();
    }
}

