package vidu_3.refactor;

import java.util.Scanner;

public class PrimePrinter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Nhập n1 đảm bảo n1 phải là số dương
        int n1;
        do {
            n1 = inputNumber(scanner, "n1");
            if (n1 <= 0) {
                System.out.println("Lỗi: n1 phải là số nguyên dương (n1 > 0). Vui lòng nhập lại!");
            }
        } while (n1 <= 0);
        
        // Nhập n2 đảm bảo n2 > n1
        int n2;
        do {
            n2 = inputNumber(scanner, "n2");
            if (n2 <= n1) {
                System.out.printf("Lỗi: n2 phải lớn hơn n1 (n2 > %d). Vui lòng nhập lại!%n", n1);
            }
        } while (n2 <= n1);
        
        // Hàm in danh sách số nguyên tố
        printPrimes(n1, n2);
        
        scanner.close();
    }

    /**
     * Hàm nhập số nguyên từ bàn phím.
     *
     * @param scanner Đối tượng Scanner để đọc dữ liệu
     * @param name Tên biến cần nhập (ví dụ: "n1", "n2")
     * @return Số nguyên được nhập vào
     */
    public static int inputNumber(Scanner scanner, String name) {
        System.out.print("Nhập số nguyên " + name + ": ");
        while (!scanner.hasNextInt()) {
            System.out.println("Giá trị nhập vào phải là số nguyên. Vui lòng nhập lại!");
            System.out.print("Nhập số nguyên " + name + ": ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    /**
     * Hàm kiểm tra một số nguyên có phải là số nguyên tố hay không.
     *
     * @param n Số nguyên cần kiểm tra
     * @return true nếu n là số nguyên tố, ngược lại trả về false
     */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Hàm in các số nguyên tố từ n1 đến n2.
     * Mỗi dòng chỉ in tối đa 20 số nguyên tố.
     *
     * @param n1 Giới hạn thứ nhất
     * @param n2 Giới hạn thứ hai
     */
    public static void printPrimes(int n1, int n2) {
        System.out.printf("Các số nguyên tố trong khoảng từ %d đến %d là:%n", n1, n2);
        
        int start = n1;
        int end = n2;
        int count = 0;
        boolean hasPrime = false;

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.printf("%-6d", i);
                count++;
                if (count % 20 == 0) {
                    System.out.println();
                }
                hasPrime = true;
            }
        }

        if (!hasPrime) {
            System.out.println("Không tìm thấy số nguyên tố nào trong khoảng này.");
        } else {
            if (count % 20 != 0) {
                System.out.println();
            }
            System.out.printf("Số lượng các số nguyên tố từ %d đến %d là %d%n", n1, n2, count);
        }
    }
}
