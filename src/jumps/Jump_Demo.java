package jumps;

public class Jump_Demo {
    public static void main(String[] args) {
        /*
         * 1. break: Thoát khỏi switch...case, thoát khỏi vòng lặp gần nhất
         * 2. continue: Dừng vòng lặp tại đó và nhảy sang vòng lặp tiếp theo
         * 3. return: dùng cho phương thức, kết thúc phương thức và trả về nơi gọi nó
         * */
        for (int i = 1; i <= 5; i++) {
            if (i == 2) {
//                break;
                continue;
            }
            System.out.println("Vòng lặp thứ " + i);
        }
    }
}
