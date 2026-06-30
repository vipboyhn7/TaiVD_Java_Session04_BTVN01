import java.util.Arrays;
import java.util.Scanner;

public class BubbleSortDescending {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần của mảng: ");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        bubbleSortDesc(arr);
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        sc.close();
    }

    public static void bubbleSortDesc(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
