
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    //3
    public static void validateRadius(double radius)
            throws IllegalArgumentException {

        if (radius < 0) {
            throw new IllegalArgumentException(
                    "Radius cannot be negative!");
        }
    }

    public static void main(String[] args) {

        Scanner inpt = new Scanner(System.in);

        //1
        int num1 = 0;
        int num2 = 0;

        while (true) {
            try {
                System.out.println("Input first number:");
                num1 = inpt.nextInt();

                System.out.println("Input second number:");
                num2 = inpt.nextInt();

                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
                System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid integers!");
                inpt.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Error: Cannot divide by zero!");
                break;
            }
        }

        //2
        int number = 0;

        while (true) {
            try {
                System.out.println("Input a number:");
                number = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

        //3
        double radius = 0;

        while (true) {
            try {
                System.out.println("Enter radius:");
                radius = inpt.nextDouble();

                validateRadius(radius);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number!");
                inpt.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;

        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);

        //4
        int count = 0;

        while (true) {
            try {
                System.out.println("Enter the count of numbers:");
                count = inpt.nextInt();

                if (count <= 0) {
                    throw new IllegalArgumentException(
                            "Count must be greater than zero!");
                }

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        double sum = 0;

        for (int i = 1; i <= count; i++) {
            while (true) {
                try {
                    System.out.println("Enter an integer:");
                    int a = inpt.nextInt();
                    sum += a;
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid integer!");
                    inpt.nextLine();
                }
            }
        }

        double average = sum / count;
        System.out.println("The average is: " + average);

        //5
        int first = 0;
        int second = 0;
        int third = 0;

        while (true) {
            try {
                System.out.println("Input the first number:");
                first = inpt.nextInt();

                System.out.println("Input the second number:");
                second = inpt.nextInt();

                System.out.println("Input the third number:");
                third = inpt.nextInt();

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid integers!");
                inpt.nextLine();
            }
        }

        System.out.println("The result is: " + (first + second == third));

        //6
        inpt.nextLine();

        System.out.println("Input a word:");
        String word = inpt.nextLine();

        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        System.out.println("Reverse word: " + reverse);

        //7
        int num = 0;

        while (true) {
            try {
                System.out.println("Enter a number:");
                num = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        if (num % 2 == 0) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }

        //8
        double c = 0;

        while (true) {
            try {
                System.out.println("Enter temperature in Centigrade:");
                c = inpt.nextDouble();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number!");
                inpt.nextLine();
            }
        }

        double f = (c * 9 / 5) + 32;

        System.out.println("Temperature in Fahrenheit is: " + f);

        //9
        inpt.nextLine();

        System.out.println("Input a string:");
        String text = inpt.nextLine();

        int index;

        while (true) {
            try {
                System.out.println("Input a number:");
                index = inpt.nextInt();

                System.out.println(text.charAt(index));
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();

            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid string index!");
            }
        }

        //10
        double width = 0;
        double height = 0;

        while (true) {
            try {
                System.out.println("Enter Width:");
                width = inpt.nextDouble();

                System.out.println("Enter Height:");
                height = inpt.nextDouble();

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid numbers!");
                inpt.nextLine();
            }
        }

        double rectangleArea = width * height;
        double rectanglePerimeter = 2 * (width + height);

        System.out.printf("Area is = %.2f%n", rectangleArea);
        System.out.printf("Perimeter is = %.2f%n", rectanglePerimeter);

        //11
        int n1 = 0;
        int n2 = 0;

        while (true) {
            try {
                System.out.println("Input first integer:");
                n1 = inpt.nextInt();

                System.out.println("Input second integer:");
                n2 = inpt.nextInt();

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid integers!");
                inpt.nextLine();
            }
        }

        if (n1 != n2) {
            System.out.println(n1 + " != " + n2);
        }

        if (n1 < n2) {
            System.out.println(n1 + " < " + n2);
        }

        if (n1 <= n2) {
            System.out.println(n1 + " <= " + n2);
        }

        //12
        int seconds = 0;

        while (true) {
            try {
                System.out.println("Input seconds:");
                seconds = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;

        System.out.printf("%02d:%02d:%02d%n",
                hours, minutes, remainingSeconds);

        //13
        int numA = 0;
        int numB = 0;
        int numC = 0;
        int numD = 0;

        while (true) {
            try {
                System.out.println("Input first number:");
                numA = inpt.nextInt();

                System.out.println("Input second number:");
                numB = inpt.nextInt();

                System.out.println("Input third number:");
                numC = inpt.nextInt();

                System.out.println("Input fourth number:");
                numD = inpt.nextInt();

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid integers!");
                inpt.nextLine();
            }
        }

        if (numA == numB && numB == numC && numC == numD) {
            System.out.println("Numbers are equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }

        //14
        int number14 = 0;

        while (true) {
            try {
                System.out.println("Input a number:");
                number14 = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        if (number14 > 0) {
            System.out.println("Number is positive");
        } else if (number14 < 0) {
            System.out.println("Number is negative");
        } else {
            System.out.println("Number is zero");
        }

        //15
        int positive = 0;
        int negative = 0;
        int zero = 0;

        int number15 = 0;

        while (true) {
            try {
                System.out.println("Enter a number:");
                number15 = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        while (number15 != -1) {
            if (number15 > 0) {
                positive++;
            } else if (number15 < 0) {
                negative++;
            } else {
                zero++;
            }

            while (true) {
                try {
                    System.out.println("Enter a number:");
                    number15 = inpt.nextInt();
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid integer!");
                    inpt.nextLine();
                }
            }
        }

        System.out.println(positive + " positives");
        System.out.println(zero + " zero");
        System.out.println(negative + " negatives");

        //16
        int number16 = 0;

        while (true) {
            try {
                System.out.println("Input an integer:");
                number16 = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        int reversed = 0;

        while (number16 != 0) {
            int digit = number16 % 10;
            reversed = reversed * 10 + digit;
            number16 = number16 / 10;
        }

        System.out.println("Reverse number: " + reversed);

        //17
        int number17 = 0;

        while (true) {
            try {
                System.out.println("Enter the number:");
                number17 = inpt.nextInt();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer!");
                inpt.nextLine();
            }
        }

        int large = number17;
        int small = number17;

        System.out.println("Do you want to continue? (y/n)");
        char choice = inpt.next().charAt(0);

        while (choice == 'y' || choice == 'Y') {

            while (true) {
                try {
                    System.out.println("Enter the number:");
                    number17 = inpt.nextInt();
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid integer!");
                    inpt.nextLine();
                }
            }

            if (number17 > large) {
                large = number17;
            }

            if (number17 < small) {
                small = number17;
            }

            System.out.println("Do you want to continue? (y/n)");
            choice = inpt.next().charAt(0);
        }

        System.out.println("The large number: " + large);
        System.out.println("The small number: " + small);

        //18
        inpt.nextLine();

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
