package ExceptionQ3;

import java.util.Scanner;

public class WeekDays {
    public static void main(String[] args) {

        // Array storing weekdays
        String[] days = {
            "Sunday", "Monday", "Tuesday",
            "Wednesday", "Thursday", "Friday", "Saturday"
        };

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter day index (0-6): ");
            int index = sc.nextInt();

            // Print day name
            System.out.println("Day is: " + days[index]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid day index! Please enter a value between 0 and 6.");
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
        }

        sc.close();
    }
}
