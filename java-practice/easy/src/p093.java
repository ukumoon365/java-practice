import java.util.Scanner;

public class p093 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 2진수를 10진수로 변환
        // 1. 정수 입력
        // 2. 10진수 변환 및 출력

        long binary = sc.nextLong();

        long power = 1;
        long result = 0;

        // 2진수 계산
        while (binary > 0) {
            result += (binary%10) * power;
            power *= 2;
            binary /= 10;

        }
        // 결과 출력
        System.out.println(result);

    }
}
