package decision_marking;

import java.util.Scanner;

public class If_Demo {
    public static void main(String[] args) {
        //1. Nhập điểm trung bình của sinh viên, in ra câu "Chúc mừng bạn đã vượt qua môn học" nếu điểm TB >=5
        //- 1.1> Khởi tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
        //- 1.2> Thông báo nhập dữ liệu
        System.out.println("Nhập vào điểm trung bình của bạn:");
        //- 1.3> Sử dụng các phương thức của scanner lấy dữ liệu nhập lưu vào biến
        float avgMark = Float.parseFloat(scanner.nextLine());
        // Sử dụng câu lệnh if-elseif-else để xét điều kiện in ra câu chúc mừng
        if (avgMark >= 5) {
            System.out.println("Chúc mừng bạn đã vượt qua môn học");
        }
        //2. Nhập vào tuổi của bạn và in ra tiền vé xe bus: 0-6, >60 miễn phí, 7-59: 10000
        System.out.println("Nhập vào tuổi của bạn:");
        int age = Integer.parseInt(scanner.nextLine());
        if (age <= 6 || age > 60) {
            System.out.println("Bạn được miễn phí vé xe bus");
        } else {
            System.out.println("Tiền vé xe bus của bạn là: 10.000 VNĐ");
        }
        //3. 0-6, > 60 miễn phí, 6-18 tuổi:5.000VNĐ, 19-59: 10.000VNĐ
        if (age <= 6 || age > 60) {
            System.out.println("Bạn được miễn phí vé xe bus");
        } else if (age <= 18) {
            System.out.println("Tiền vé xe bus của bạn là: 5.000 VNĐ");
        } else {
            System.out.println("Tiền vé xe bus của bạn là: 10.000 VNĐ");
        }
        //4: 0-. > 60 miễn phí, 6-15: 3.000 VNĐ, 16-18: 5.000 VNĐ, 19-59: 10000 VNĐ
        if (age <= 6 || age > 60) {
            System.out.println("Bạn được miễn phí vé xe bus");
        } else if (age <= 12) {
            System.out.println("Tiền vé xe bus của bạn là: 3.000 VNĐ");
        } else if (age <= 18) {
            System.out.println("Tiền vé xe bus của bạn l: 5.000 VNĐ");
        } else {
            System.out.println("Tiền vé xe bus của bạn là: 10.000 VNĐ");
        }



    }
}
