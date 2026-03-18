import java.util.Random;
import java.util.Scanner;

public class SinhVienThiDo {
    public static void main(String[] args){
        int size;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        size = scanner.nextInt();

        int diemThi[] = new int[size];
        Random number = new Random();
        for (int i = 0; i < diemThi.length; i++){
            diemThi[i] = number.nextInt(10);
            System.out.println("Điểm thi sinh viên " + (i + 1) + ": " + diemThi[i]);
        }

        int count = 0;
        for (int i = 0; i < diemThi.length; i++){
            if (diemThi[i] >= 5){
                count++;
            }
        }
        System.out.println("-------------------------");
        System.out.println("Số lượng sinh viên vượt qua kỳ thi: " + count);
    }
}
