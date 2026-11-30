import java.util.Scanner;

public class p092 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 10진수를 2진수로 변환
        // 1. 정수 입력
        // 2. 0 판별
        //      1) 2진수 변환 및 출력

        int n = sc.nextInt();

        // 0 판별 if문
        if (n == 0) {
            System.out.println(0);
        } else {
            String binary = "";
            // 2진수 계산
            while (n > 0) {
                binary = (n%2) + binary;
                n /= 2;
            }
            System.out.println(binary);
        }
    }
}