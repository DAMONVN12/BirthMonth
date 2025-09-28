import java.util.Scanner;
public class Birthmonth {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your birth month");

        if (in.hasNextInt()) {
            int month = in.nextInt();
            in.nextLine();

            if (month >= 1 && month <= 12) {
                System.out.println(" Your birth month is " + month);
            } else {
                System.out.println(" Invalid month " + month);
            }
        } else {
            String badInput = in.nextLine();
            System.out.println(" Invalid input: " + badInput);
            System.out.println(" Run the program again and enter a number between 1 and 12");

        }
        in.close();














    }
}