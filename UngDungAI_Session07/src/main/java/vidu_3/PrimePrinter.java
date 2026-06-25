package vidu_3;

import java.util.Scanner;

public class PrimePrinter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nhập số nguyên n1: ");
        int n1 = scanner.nextInt();
        System.out.print("Nhập số nguyên n2: ");
        int n2 = scanner.nextInt();

        System.out.printf("Các số nguyên tố trong khoảng từ %d đến %d là:%n", n1, n2);
        
        int start = Math.min(n1, n2);
        int end = Math.max(n1, n2);
        boolean hasPrime = false;
        int count = 0;

        for (int i = start; i <= end; i++) {
            if (i < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(i + " ");
                count++;
                if (count % 20 == 0) {
                    System.out.println();
                }
                hasPrime = true;
            }
        }
        
        if (!hasPrime) {
            System.out.println("Không tìm thấy số nguyên tố nào trong khoảng này.");
        } else if (count % 20 != 0) {
            System.out.println();
        }
        
        scanner.close();
    }
}
