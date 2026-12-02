import java.util.Scanner;

public class p096 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 분을 "H:MM" 형식을 변환
        // 1. 분 입력
        // 2. 시간, 분 계산
        // 3. 결과 출력

        int m = sc.nextInt();

        int h = m / 60;
        int remain = m % 60;

        // 결과 출력
        System.out.printf("%d:%02d%n", h, remain);
    }
}

