package loop;

import java.util.Scanner;

public class Do_While_Demo {
    public static void main(String[] args) {
        /*
         * Xây dựng ứng dụng bán đồ ăn sáng ở căng tin cho sinh viên.
         * Yêu cầu: phải thị menu các đồ ăn cho sinh viên chọn, sinh viên
         * có thể chọn nhiều món ăn đến khi nào thoát thì thôi
         * Phân tích:
         *   - Menu phải hiện thị ít nhất 1 lần
         *   - Menu phải lặp đi lặp lại đến khi nào thoát thì thôi
         * */
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("***********ĐỒ ĂN SÁNG**************");
            System.out.println("1. Phở bò Kobe");
            System.out.println("2. Phở gà Việt Nam");
            System.out.println("3. Xôi trứng thịt");
            System.out.println("4. Bánh mỳ pate");
            System.out.println("5. Mỳ tôm không người lái");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Bạn vừa chọn phở bò Kobe");
                    break;
                case 2:
                    System.out.println("Bạn vừa chọn phở gà Việt Nam");
                    break;
                case 3:
                    System.out.println("Bạn vừa chọn xôi trứng thịt");
                    break;
                case 4:
                    System.out.println("Bạn vừa chọn bành mỳ pate");
                    break;
                case 5:
                    System.out.println("Bạn vừa chọn mỳ tôm không người lái");
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập vào từ 1-6");
            }
        } while (true);
    }
}
