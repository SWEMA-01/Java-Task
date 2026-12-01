import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number1:");
        int number1 = input.nextInt();
        System.out.println("Enter number2:");
        int number2 = input.nextInt();
        System.out.println("Enter number3:");
        int number3 = input.nextInt();
        if (number1 >= number2 && number1 >= number3) {
            System.out.println(number1);
        } else if (number2 >= number3) {
            System.out.println(number2);
        } else {
            System.out.println(number3);
        }


        //2
        System.out.println("Enter String");
        String name = input.nextLine();
        System.out.println("Enter the number:");
        int num4 = input.nextInt();
        System.out.println(name.indexOf(num4));


        //3
        System.out.println("Entar numberOne:");
        int num1 = input.nextInt();
        System.out.println("Enter number two:");
        int num2 = input.nextInt();
        System.out.println("Enter number three:");
        int num3 = input.nextInt();
        int sum = num1 + num2 + num3;
        if (num1 == 1) {
            System.out.println("stop");
        }
        System.out.println(sum);


        //4
        int[] array = {10, -21, 30, 31, -25};
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (array[i] > 0) {
                System.out.println(" is positive number:");
            } else {
                System.out.println(" is nagaitive number:");
            }
        }


        //5
        String[] names1 = {"Twuiq", "Bootcamp", "Student", "Java"};
        System.out.println(names1);
    }
}