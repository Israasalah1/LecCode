/*import java.util.Scanner;

public class VotingEligibility {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("Eligible for vote");
        } else {
            System.out.println("Not Eligible for vote");
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class EvenOrOdd {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class NumberType {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if (num > 0) {
            System.out.println("Positive number");
        } else if (num < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Zero");
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class LargestOfThree {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = input.nextInt();

        System.out.print("Enter second number: ");
        int b = input.nextInt();

        System.out.print("Enter third number: ");
        int c = input.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Largest number is: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest number is: " + b);
        } else {
            System.out.println("Largest number is: " + c);
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class DayName {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = input.nextInt();

        if (day == 1) {
            System.out.println("Saturday");
        } else if (day == 2) {
            System.out.println("Sunday");
        } else if (day == 3) {
            System.out.println("Monday");
        } else if (day == 4) {
            System.out.println("Tuesday");
        } else if (day == 5) {
            System.out.println("Wednesday");
        } else if (day == 6) {
            System.out.println("Thursday");
        } else if (day == 7) {
            System.out.println("Friday");
        } else {
            System.out.println("Invalid day number");
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class LargestOfTwo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        if (num1 > num2) {
            System.out.println("Largest number is: " + num1);
        } else if (num2 > num1) {
            System.out.println("Largest number is: " + num2);
        } else {
            System.out.println("Both numbers are equal");
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class SmallestOfThree {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = input.nextInt();

        System.out.print("Enter second number: ");
        int b = input.nextInt();

        System.out.print("Enter third number: ");
        int c = input.nextInt();

        if (a <= b && a <= c) {
            System.out.println("Smallest number is: " + a);
        } else if (b <= a && b <= c) {
            System.out.println("Smallest number is: " + b);
        } else {
            System.out.println("Smallest number is: " + c);
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class DayNumberIf {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter day name: ");
        String dayName = input.nextLine().toLowerCase();

        if (dayName.equals("saturday")) {
            System.out.println("Day number: 1");
        } else if (dayName.equals("sunday")) {
            System.out.println("Day number: 2");
        } else if (dayName.equals("monday")) {
            System.out.println("Day number: 3");
        } else if (dayName.equals("tuesday")) {
            System.out.println("Day number: 4");
        } else if (dayName.equals("wednesday")) {
            System.out.println("Day number: 5");
        } else if (dayName.equals("thursday")) {
            System.out.println("Day number: 6");
        } else if (dayName.equals("friday")) {
            System.out.println("Day number: 7");
        } else {
            System.out.println("Invalid day name");
        }

        input.close();
    }
}

 */

/*
import java.util.Scanner;

public class GrossWeeklySalary {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final int RATE = 15;
        int hours = 0;

        // Keep asking until hours are valid (<= 40)
        while (hours <= 0 || hours > 40) {
            System.out.print("Enter working hours (max 40): ");
            hours = input.nextInt();

            if (hours > 40) {
                System.out.println("Hours cannot exceed 40. Try again.");
            }
        }

        int grossSalary = hours * RATE;

        System.out.println("Gross weekly salary = $" + grossSalary);

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class AddTwoNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char choice;

        do {
            System.out.print("Enter first number: ");
            int num1 = input.nextInt();

            System.out.print("Enter second number: ");
            int num2 = input.nextInt();

            int sum = num1 + num2;
            System.out.println("Sum = " + sum);

            System.out.print("Do you want to add more numbers? (y/n): ");
            choice = input.next().toLowerCase().charAt(0);

        } while (choice == 'y');

        System.out.println("Program ended.");
        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class CashierProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int itemsCount = input.nextInt();

        double totalCost = 0;

        for (int i = 1; i <= itemsCount; i++) {
            System.out.print("Enter price of item " + i + ": ");
            double price = input.nextDouble();
            totalCost += price;
        }

        System.out.println("Total cost = $" + totalCost);

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class CheckForA {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = input.nextLine();

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == 'A' || word.charAt(i) == 'a') {
                System.out.println("Letter A found!");
                break;
            }
        }

        input.close();
    }
}

 */
/*
import java.util.Scanner;

public class StudentsAverage {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int students = 3;
        int tests = 4;

        for (int i = 1; i <= students; i++) {
            double sum = 0;

            System.out.println("\nEnter scores for Student " + i);

            for (int j = 1; j <= tests; j++) {
                System.out.print("Test " + j + ": ");
                double score = input.nextDouble();
                sum += score;
            }

            double average = sum / tests;
            System.out.println("Average score for Student " + i + " = " + average);
        }

        input.close();
    }
}

 */
/*
public class PrintOneToTen {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}

 */
/*
public class PrintHello {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println("Hello");
        }
    }
}

 */
/*
public class PrintEvenNumbers {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}

 */

public class EvenOddNumbers {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                System.out.println(i + " is Even");
            } else {
                System.out.println(i + " is Odd");
            }
        }
    }
}


/*
public class PrintTenToOne {

    public static void main(String[] args) {

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }
}

 */
/*
public class MethodExample {

    public static int calculateSum(int number1, int number2) {
        int sum = number1 + number2;
        return sum;
    }

    public static void main(String[] args) {
        int result = calculateSum(5, 7);
        System.out.println("Sum = " + result);
    }
}

 */
/*
import java.util.Scanner;

public class RectangleMethods {


    public static double calculateArea(double length, double width) {
        return length * width;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        double area = calculateArea(length, width);

        System.out.println("Area of rectangle = " + area);

        input.close();
    }
}
*/

