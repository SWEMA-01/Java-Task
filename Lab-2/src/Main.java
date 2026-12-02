
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1
        String[] names = {"cat", "dog", "red", "is", "am"};
        int maxLength = 0;

        for (int i = 0; i < names.length; i++) {
            if (names[i].length() > maxLength) {
                maxLength = names[i].length();
            }
        }

        for (int i = 0; i < names.length; i++) {
            if (names[i].length() == maxLength) {
                System.out.println(names[i]);
            }
        }

        // 2
        int[] arr = {1, 1, 1, 3, 3, 5};
        int[] targets = {3, 1, 9};

        for (int num : targets) {
            int count = 0;

            for (int x : arr) {
                if (x == num) count++;
            }

            System.out.println(num + " occurs " + count +
                    (count == 1 ? " time" : " times"));
        }

        // 3
        int[] array = {1, 4, 17, 7, 25, 3, 100};
        int k = 3;

        Arrays.sort(array);

        for (int i = array.length - 1; i >= array.length - k; i--) {
            System.out.println(array[i]);
        }

        // 4
        int[] arrayA = {5, 4, 3, 2, 1};

        System.out.println("Original Array:");
        for (int i = 0; i < arrayA.length; i++) {
            System.out.print(arrayA[i] + " ");
        }

        reverseArray(arrayA);

        System.out.println("\nReversed Array:");
        for (int i = 0; i < arrayA.length; i++) {
            System.out.print(arrayA[i] + " ");
        }

        // 5
        int[] arrA = null;
        int choice;

        do {
            System.out.println("\n1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter size: ");
                    int n = sc.nextInt();

                    if (n <= 0) {
                        System.out.println("Invalid size!");
                        break;
                    }

                    arrA = new int[n];

                    for (int i = 0; i < n; i++) {
                        arrA[i] = sc.nextInt();
                    }
                    break;

                case 2:
                    if (arrA != null) {
                        for (int x : arrA) {
                            System.out.print(x + " ");
                        }
                        System.out.println();
                    } else {
                        System.out.println("Please enter array first!");
                    }
                    break;

                case 3:
                    if (arrA != null) {
                        System.out.print("Enter element to search: ");
                        int target = sc.nextInt();

                        int idx = -1;

                        for (int i = 0; i < arrA.length; i++) {
                            if (arrA[i] == target) {
                                idx = i;
                                break;
                            }
                        }

                        System.out.println(idx != -1 ?
                                "Found at index " + idx : "Not found");

                    } else {
                        System.out.println("Please enter array first!");
                    }
                    break;

                case 4:
                    if (arrA != null) {
                        for (int i = 0; i < arrA.length - 1; i++) {
                            for (int j = 0; j < arrA.length - i - 1; j++) {
                                if (arrA[j] > arrA[j + 1]) {
                                    int temp = arrA[j];
                                    arrA[j] = arrA[j + 1];
                                    arrA[j + 1] = temp;
                                }
                            }
                        }

                        System.out.println("Sorted successfully!");

                    } else {
                        System.out.println("Please enter array first!");
                    }
                    break;

                case 5:
                    System.out.println("Stopped");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        // 6
        System.out.print("Enter the minimum value of the range: ");
        int min = sc.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int max = sc.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int randomCount = sc.nextInt();

        if (min <= max && randomCount > 0) {
            System.out.println("Random numbers within the specified range:");

            for (int i = 0; i < randomCount; i++) {
                System.out.print(generateRandom(min, max));

                if (i < randomCount - 1) {
                    System.out.print(" - ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Invalid input!");
        }

        // 7
        sc.nextLine();

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        int totalScore = checkLength(password)
                + checkSpecialCharacters(password)
                + checkUpperCaseLowerCase(password);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }

        // 8
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int fibCount = sc.nextInt();

        if (fibCount > 0) {
            System.out.println("Fibonacci sequence with " + fibCount + " terms:");
            generateFibonacci(fibCount);
        } else {
            System.out.println("Invalid number!");
        }

        sc.close();
    }

    // 4
    static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    // 6
    static int generateRandom(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    // 7
    static int checkLength(String password) {
        if (password.length() >= 8) {
            return 3;
        } else if (password.length() >= 6) {
            return 2;
        }
        return 0;
    }

    // 7
    static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (!Character.isLetterOrDigit(password.charAt(i))) {
                return 2;
            }
        }
        return 0;
    }
    // 7
    static int checkUpperCaseLowerCase(String password) {
        boolean upper = false;
        boolean lower = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                upper = true;
            }
            if (Character.isLowerCase(password.charAt(i))) {
                lower = true;
            }
        }
        if (upper && lower) {
            return 3;
        }
        return 0;
    }
    // 8
    static void generateFibonacci(int n) {
        int first = 0;
        int second = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
