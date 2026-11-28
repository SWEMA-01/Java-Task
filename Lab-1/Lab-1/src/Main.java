import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1
        Scanner inpt = new Scanner(System.in);
        System.out.println("Input first number:");
        int num1 = inpt.nextInt();
        System.out.println("Input second number:");
        int num2 = inpt.nextInt();
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
        System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
        System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));
        //2
        System.out.println("Input a number:");
        int number = inpt.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        //3
        System.out.println("Enter radius:");
        double radius = inpt.nextDouble();
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);
        //4
        System.out.println("Enter the count of numbers:");
        int count = inpt.nextInt();
        double sum = 0;
        for (int i = 1; i <= count; i++) {
            System.out.println("Enter an integer:");
            int a = inpt.nextInt();
            sum += a;
        }
        double average = sum / count;
        System.out.println("The average is: " + average);
        //5
        System.out.println("Input the first number:");
        int first = inpt.nextInt();
        System.out.println("Input the second number:");
        int second = inpt.nextInt();
        System.out.println("Input the third number:");
        int third = inpt.nextInt();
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
        System.out.println("Enter a number:");
        int num = inpt.nextInt();
        if (num % 2 == 0) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }
        //8
        System.out.println("Enter temperature in Centigrade:");
        double c = inpt.nextDouble();
        double f = (c * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit is: " + f);
        //9
        inpt.nextLine();
        System.out.println("Input a string:");
        String text = inpt.nextLine();
        System.out.println("Input a number:");
        int index = inpt.nextInt();
        System.out.println(text.charAt(index));
        //10
        System.out.println("Enter Width:");
        double width = inpt.nextDouble();
        System.out.println("Enter Height:");
        double height = inpt.nextDouble();
        double rectangleArea = width * height;
        double rectanglePerimeter = 2 * (width + height);
        System.out.printf("Area is = %.2f%n", rectangleArea);
        System.out.printf("Perimeter is = %.2f%n", rectanglePerimeter);
        //11
        System.out.println("Input first integer:");
        int n1 = inpt.nextInt();
        System.out.println("Input second integer:");
        int n2 = inpt.nextInt();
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
        System.out.println("Input seconds:");
        int seconds = inpt.nextInt();
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;
        System.out.printf("%02d:%02d:%02d%n",
                hours, minutes, remainingSeconds);
        //13
        System.out.println("Input first number:");
        int numA = inpt.nextInt();
        System.out.println("Input second number:");
        int numB = inpt.nextInt();
        System.out.println("Input third number:");
        int numC = inpt.nextInt();
        System.out.println("Input fourth number:");
        int numD = inpt.nextInt();
        if (numA == numB && numB == numC && numC == numD) {
            System.out.println("Numbers are equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }
        //14
        System.out.println("Input a number:");
        int number14 = inpt.nextInt();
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
        System.out.println("Enter a number:");
        int number15 = inpt.nextInt();
        while (number15 != -1) {
            if (number15 > 0) {
                positive++;
            } else if (number15 < 0) {
                negative++;
            } else {
                zero++;
            }
            System.out.println("Enter a number:");
            number15 = inpt.nextInt();
        }
        System.out.println(positive + " positives");
        System.out.println(zero + " zero");
        System.out.println(negative + " negatives");
        //16
        System.out.println("Input an integer:");
        int number16 = inpt.nextInt();
        int reversed = 0;
        while (number16 != 0) {
            int digit = number16 % 10;
            reversed = reversed * 10 + digit;
            number16 = number16 / 10;
        }
        System.out.println("Reverse number: " + reversed);
        //17
        System.out.println("Enter the number:");
        int number17 = inpt.nextInt();
        int large = number17;
        int small = number17;
        System.out.println("Do you want to continue? (y/n)");
        char choice = inpt.next().charAt(0);
        while (choice == 'y' || choice == 'Y') {
            System.out.println("Enter the number:");
            number17 = inpt.nextInt();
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
    }
}



