package practice;

import java.util.Scanner;

public class Execise02 {
    public static void main(String[] args) {
        int cntStudent = 0;
        float sumMarks = 0;
        int no = 1;
        float max = Float.MIN_VALUE;
        float min = Float.MAX_VALUE;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("********MENU NHẬP ĐIỂM***********");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập vào các điểm học viên");
                    while (true) {
                        System.out.printf("Nhập điểm học viên thứ %d: ", no);
                        float mark = Float.parseFloat(scanner.nextLine());
                        if (mark == -1) {
                            break;
                        }
                        if (mark < 0 || mark > 10) {
                            System.err.println("Điểm học viên trong khoảng 0-10, vui lòng nhập lại");
                            continue;
                        }
                        //Tính xếp loại học lực dựa vào mark
                        String rank;
                        if (mark < 5) {
                            rank = "Yếu";
                        } else if (mark < 7) {
                            rank = "Trung bình";
                        } else if (mark < 8) {
                            rank = "Khá";
                        } else if (mark < 9) {
                            rank = "Giỏi";
                        } else {
                            rank = "Xuất sắc";
                        }
                        //In ra xếp loại
                        System.out.printf("Học viên thứ %d xếp loại %s\n", no, rank);
                        //Đếm sinh viên
                        cntStudent++;
                        //Tính tổng điểm sinh viên
                        sumMarks += mark;
                        //Tính min và max
                        if (max < mark) {
                            max = mark;
                        }
                        if (min > mark) {
                            min = mark;
                        }
                        //Tăng số thứ tự của sinh viên
                        no++;
                    }
                    break;
                case 2:
                    System.out.printf("Số SV: %d - Điểm trung bình: %.1f - Điểm cao nhất: %.1f - Điểm thấp nhất: %.1f\n",
                            cntStudent, sumMarks / cntStudent, max, min);
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập từ 1-3");
            }
        } while (true);

    }
}
