
import java.util.Scanner;

public class Main {

    // Method 1: readInt
    // Used in questions: 1, 2, 4, 5, 7, 9, 11, 12, 13, 14, 15, 16, 17
    // Handles NumberFormatException when the user enters invalid integer input.
    public static int readInt(Scanner inpt, String message) {
        while (true) {
            try {
                System.out.println(message);
                return Integer.parseInt(inpt.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer!");
            }
        }
    }

    // Method 2: readDouble
    // Used in questions: 3, 8, 10
    // Handles NumberFormatException for invalid decimal input.
    // Handles IllegalArgumentException if the value is not finite.
    public static double readDouble(Scanner inpt, String message) {
        while (true) {
            try {
                System.out.println(message);
                double value = Double.parseDouble(inpt.nextLine().trim());

                if (!Double.isFinite(value)) {
                    throw new IllegalArgumentException("Value must be finite");
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Method 3: validateRadius
    // Used in question: 3
    // Uses throw to prevent negative radius values.
    // Uses throws to declare IllegalArgumentException.
    public static double validateRadius(double radius)
            throws IllegalArgumentException {

        if (radius < 0) {
            throw new IllegalArgumentException(
                    "Radius cannot be negative!");
        }

        return radius;
    }

    public static void main(String[] args) {

        Scanner inpt = new Scanner(System.in);

        // 1
        int num1 = readInt(inpt, "Input first number:");
        int num2 = readInt(inpt, "Input second number:");

        System.out.println(num1 + " + " + num2 + " = " + ((long) num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + ((long) num1 - num2));
        System.out.println(num1 + " x " + num2 + " = " + ((long) num1 * num2));

        // Exception handling: Prevent division by zero.
        if (num2 != 0) {
            System.out.println(num1 + " / " + num2 + " = " + ((double) num1 / num2));
            System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));
        } else {
            System.out.println("Error: Cannot divide by zero!");
        }

        // 2
        int number = readInt(inpt, "Input a number:");

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + ((long) number * i));
        }

        // 3
        double radius;

        while (true) {
            try {
                radius = readDouble(inpt, "Enter radius:");
                validateRadius(radius);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;

        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);

        // 4
        int count;

        do {
            count = readInt(inpt, "Enter the count of numbers:");
            if (count <= 0) {
                System.out.println("Count must be greater than zero!");
            }
        } while (count <= 0);

        double sum = 0;

        for (int i = 1; i <= count; i++) {
            int a = readInt(inpt, "Enter an integer:");
            sum += a;
        }

        double average = sum / count;
        System.out.println("The average is: " + average);

        // 5
        int first = readInt(inpt, "Input the first number:");
        int second = readInt(inpt, "Input the second number:");
        int third = readInt(inpt, "Input the third number:");

        System.out.println("The result is: " +
                ((long) first + second == third));

        // 6
        System.out.println("Input a word:");
        String word = inpt.nextLine();

        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        System.out.println("Reverse word: " + reverse);

        // 7
        int num = readInt(inpt, "Enter a number:");

        if (num % 2 == 0) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }

        // 8
        double c = readDouble(inpt,
                "Enter temperature in Centigrade:");

        double f = (c * 9 / 5) + 32;

        System.out.println("Temperature in Fahrenheit is: " + f);

        // 9
        System.out.println("Input a string:");
        String text = inpt.nextLine();

        int index;

        while (true) {
            index = readInt(inpt, "Input a number:");

            try {
                // Exception handling: Prevent invalid string index.
                if (index < 0 || index >= text.length()) {
                    throw new StringIndexOutOfBoundsException(
                            "Index must be between 0 and " +
                                    (text.length() - 1));
                }

                System.out.println(text.charAt(index));
                break;

            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // 10
        double width;
        double height;

        do {
            width = readDouble(inpt, "Enter Width:");
            if (width < 0) {
                System.out.println("Width cannot be negative!");
            }
        } while (width < 0);

        do {
            height = readDouble(inpt, "Enter Height:");
            if (height < 0) {
                System.out.println("Height cannot be negative!");
            }
        } while (height < 0);

        double rectangleArea = width * height;
        double rectanglePerimeter = 2 * (width + height);

        System.out.printf("Area is = %.2f%n", rectangleArea);
        System.out.printf("Perimeter is = %.2f%n", rectanglePerimeter);

        // 11
        int n1 = readInt(inpt, "Input first integer:");
        int n2 = readInt(inpt, "Input second integer:");

        if (n1 != n2) {
            System.out.println(n1 + " != " + n2);
        }

        if (n1 < n2) {
            System.out.println(n1 + " < " + n2);
        }

        if (n1 <= n2) {
            System.out.println(n1 + " <= " + n2);
        }

        // 12
        int seconds;

        do {
            seconds = readInt(inpt, "Input seconds:");

            if (seconds < 0) {
                System.out.println("Seconds cannot be negative!");
            }
        } while (seconds < 0);

        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;

        System.out.printf("%02d:%02d:%02d%n",
                hours, minutes, remainingSeconds);

        // 13
        int numA = readInt(inpt, "Input first number:");
        int numB = readInt(inpt, "Input second number:");
        int numC = readInt(inpt, "Input third number:");
        int numD = readInt(inpt, "Input fourth number:");

        if (numA == numB && numB == numC && numC == numD) {
            System.out.println("Numbers are equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }

        // 14
        int number14 = readInt(inpt, "Input a number:");

        if (number14 > 0) {
            System.out.println("Number is positive");
        } else if (number14 < 0) {
            System.out.println("Number is negative");
        } else {
            System.out.println("Number is zero");
        }

        // 15
        int positive = 0;
        int negative = 0;
        int zero = 0;

        int number15 = readInt(inpt,
                "Enter a number (-1 to stop):");

        while (number15 != -1) {

            if (number15 > 0) {
                positive++;
            } else if (number15 < 0) {
                negative++;
            } else {
                zero++;
            }

            number15 = readInt(inpt,
                    "Enter a number (-1 to stop):");
        }

        System.out.println(positive + " positives");
        System.out.println(zero + " zero");
        System.out.println(negative + " negatives");

        // 16
        int number16 = readInt(inpt, "Input an integer:");

        long reversed = 0;
        int temp = Math.abs(number16);

        while (temp != 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp = temp / 10;
        }

        if (number16 < 0) {
            reversed = -reversed;
        }

        System.out.println("Reverse number: " + reversed);

        // 17
        int number17 = readInt(inpt, "Enter the number:");

        int large = number17;
        int small = number17;

        System.out.println("Do you want to continue? (y/n)");
        String choice = inpt.nextLine();

        while (choice.equalsIgnoreCase("y")) {

            number17 = readInt(inpt, "Enter the number:");

            if (number17 > large) {
                large = number17;
            }

            if (number17 < small) {
                small = number17;
            }

            System.out.println("Do you want to continue? (y/n)");
            choice = inpt.nextLine();

            while (!choice.equalsIgnoreCase("y")
                    && !choice.equalsIgnoreCase("n")) {
                System.out.println("Please enter y or n:");
                choice = inpt.nextLine();
            }
        }

        System.out.println("The large number: " + large);
        System.out.println("The small number: " + small);

        // 18
        System.out.println("Enter String:");
        String word18 = inpt.nextLine();

        int countA = 0;

        for (int i = 0; i < word18.length(); i++) {
            if (word18.charAt(i) == 'a') {
                countA++;
            }
        }

        System.out.println("Number of a's: " + countA);

        inpt.close();
    }
}
