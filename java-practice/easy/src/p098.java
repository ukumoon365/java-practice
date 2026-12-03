import java.util.Scanner;

public class p098 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 범위 실수 받을 때까지 반복 입력
        // 1. [0.0, 1.0] 범위 실수 받을 때까지 입력 반복
        // 2. 결과 출력

        double x;

        // 범위 실수를 받을 때 까지 반복 while문
        do {
            x = sc.nextDouble();
        } while (x < 0.0 || x > 1.0);

        System.out.println("입력값: " + x);
    }
}
