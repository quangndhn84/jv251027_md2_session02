package decision_marking;

import java.util.Scanner;

public class If_Practice {
    /*
     * BTUD: Nhập thông tin sinh viên gồm: mã sinh viên, tên tuổi và các điểm html, css, javascript
     * Hãy in ra thông tin sinh viên gồm:
     *   Mã SV: SV001 - Tên SV: Nguyễn Văn A - Tuổi: 18
     *   Điểm TB: 8.7 - Xếp loại: Giỏi
     * Biết rằng:
     *   <5: Yếu
     *   5 - <7: trung bình
     *   7 - <8: Khá
     *   8 - <9: Giỏi
     *   9 - 10: Xuất sắc
     * */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào mã sinh viên:");
        String studentId = scanner.nextLine();
        System.out.println("Nhập vào tên sinh viên:");
        String studentName = scanner.nextLine();
        System.out.println("Nhập vào tuổi sinh viên:");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào điểm html:");
        float html = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào điểm css:");
        float css = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào điểm javascript:");
        float javascript = Float.parseFloat(scanner.nextLine());
        //Tính TB
        float avgMark = (html + css + javascript) / 3;
        //Tính xếp loại
        String rank;
        if (avgMark < 5) {
            rank = "Yếu";
        } else if (avgMark < 7) {
            rank = "Trung bình";
        } else if (avgMark < 8) {
            rank = "Khá";
        } else if (avgMark < 9) {
            rank = "Giỏi";
        } else {
            rank = "Xuất sắc";
        }
        //IN thông tin sinh viên
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n", studentId, studentName, age);
        System.out.printf("Trung bình: %.1f - Xếp loại: %s\n", avgMark, rank);
    }
}
