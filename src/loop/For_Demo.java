package loop;

import java.util.Scanner;

public class For_Demo {
    public static void main(String[] args) {
        /*
         *  Nhập vào một số nguyên dương n>=1, tính và in ra tổng các số nguyên từ 1-n
         * - Kỹ thuật 1: tính tổng
         * sum = 0; --> cộng dồn giá trị vào sum
         * */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào một số nguyên dương:");
        int number = Integer.parseInt(scanner.nextLine());
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
        }
        System.out.printf("Tổng các số từ 1 đến %d là: %d\n", number, sum);
        // In ra giá trị trung bình trong khoảng từ 0-10: dùng vòng lặp
        int i, j;
        for (i = 0, j = 10; i < j; i++, j--) {

        }
        System.out.println("Giá trị trung bình là: " + i);
    }
}
