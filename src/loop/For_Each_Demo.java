package loop;

public class For_Each_Demo {
    public static void main(String[] args) {
        int[] numbers = {1, 3, 5, 7, 9};
        System.out.println("Các phần tử trong mảng number là:");
        for (int number : numbers) {
            System.out.printf("%d\t", number);
        }
    }
}
