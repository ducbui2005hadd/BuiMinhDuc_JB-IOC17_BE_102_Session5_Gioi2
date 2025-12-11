import java.util.Scanner;
import java.util.Random;

public class Gioi2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Nhập độ dài chuỗi (n): ");
        int n = scanner.nextInt();
        if (n < 1 || n > 1000) {
            System.out.println("Vui lòng nhập n trong khoảng từ 1 đến 1000.");
            return;
        }
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int randomIndex = random.nextInt(characters.length());
            char randomChar = characters.charAt(randomIndex);
            sb.append(randomChar);
        }
        System.out.println("Chuỗi ngẫu nhiên: \"" + sb.toString() + "\"");
        scanner.close();
    }
}