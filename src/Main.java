import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập kích thước mảng
        System.out.print("Nhap kich thuoc mang: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        // Nhập các phần tử
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Tính tổng các phần tử
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        // In kết quả
        System.out.println("Tong cac phan tu trong mang la: " + sum);

        sc.close();
    }
}