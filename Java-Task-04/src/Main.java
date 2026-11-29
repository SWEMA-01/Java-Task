import java.util.Arrays;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1
        int[] arr1 = {50, -20, 0, 30, 40, 60, 10};
        System.out.println(arr1[0] == arr1[arr1.length - 1]);

        // 2
        int[] arr2 = {1, 4, 17, 7, 25, 3, 100};
        int sum = 0;
        for (int i = 0; i < arr2.length; i++) {
            sum += arr2[i];
        }
        double average = (double) sum / arr2.length;
        System.out.println("Average: " + average);
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] > average) {
                System.out.print(arr2[i] + " " );
            }
        }
        System.out.println();

        // 3
        int[] arr3 = new int[3];
        arr3[0] = 20;
        arr3[1] = 30;
        arr3[2] = 40;
        int larger = Math.max(arr3[0], arr3[arr3.length - 1]);
        System.out.println("Larger: " + larger);

        //4
        int[] arr4 = {20, 30, 40};
        int[] newArray = arr4.clone();
        int temp = newArray[0];
        newArray[0] = newArray[newArray.length - 1];
        newArray[newArray.length - 1] = temp;
        System.out.println(Arrays.toString(newArray));

        //5
        int[] arr5 = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr5.length; i++) {
            if (arr5[i] % 2 != 0) {
                result.add(arr5[i]);
            }
        }
        for (int i = 0; i < arr5.length; i++) {
            if (arr5[i] % 2 == 0) {
                result.add(arr5[i]);
            }
        }
        System.out.println(result);

        // 6
        ArrayList<Integer> arr6 = new ArrayList<>(Arrays.asList(2, 3, 6, 6, 4));
        ArrayList<Integer> arr7 = new ArrayList<>(Arrays.asList(2, 3, 6, 6, 4));
        System.out.println(arr6.equals(arr7));
    }
}
