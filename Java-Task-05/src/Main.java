import java.util.Scanner;

public class Main {
    //1
    public static double smallest(double num1, double num2, double num3) {
        double min = num1;
        if (num2 < min) {
            min = num2;
        }
        if (num3 < min) {
            min = num3;
        }
        return min;
    }

    //2
    public static void checkNumber(int num) {
        if (num > 0) {
            System.out.println("The number is positive");
        } else if (num < 0) {
            System.out.println("The number is negative");
        } else {
            System.out.println("The number is zero");
        }
    }

    //3
    public static boolean checkPassword(String password) {
        if (password.length() < 10) {
            return false;
        }
        int count = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            }
            if (Character.isDigit(ch)) {
                count++;
            }
        }
        return count >= 2;
    }

    public static void main(String[] args) {
        //1
        Scanner input = new Scanner(System.in);
        System.out.println("Input the first number: ");
        double n1 = input.nextDouble();
        System.out.println("Input the second number: ");
        double n2 = input.nextDouble();
        System.out.println("Input the third number: ");
        double n3 = input.nextDouble();
        System.out.println("the smallest value is: " + smallest(n1, n2, n3));

        //2
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        checkNumber(number);
        input.nextLine();

        //3
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        if (checkPassword(password)) {
            System.out.println("Valid Password: ");
        } else {
            System.out.println("Invalid Password: ");
        }

    }
}




