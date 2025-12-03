package loop;

import java.util.Scanner;

public class While_Demo {
    public static void main(String[] args) {
        /*
         *  Nhập vào các số nguyên từ bàn phím, tính tổng các số nguyên vừa nhập
         * biết quá trình nhập sẽ kết thúc khi nhập vào giá trị 0
         * */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào các số nguyên:");
        int number = 1;
        int sum = 0;
        while (number != 0) {
            number = Integer.parseInt(scanner.nextLine());
            sum += number;
        }
        System.out.println("Tổng các số vừa nhập là: " + sum);
        int a = 1;
        while (a==1){
            System.out.println("Xin chào");
        }
    }
}
