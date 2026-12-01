import java.util.Scanner;

public class p094 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 10진수를 n진수로 변환
        // 1. 정수 입력
        // 2. 0 판별
        //      1) n진수 변환 및 출력

        int value = sc.nextInt();
        int base = sc.nextInt();

        // 0 판별 if문
        if (value == 0) {
            System.out.println(0);
        } else {
            String result = "";
            // n진수 계산
            while (value > 0) {
                result = (value%base) + result;
                value /= base;
            }
            // 결과 출력
            System.out.println(result);
        }
    }
}
