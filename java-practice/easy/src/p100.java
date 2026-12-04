import java.util.Scanner;

public class p100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 음수 만나면 종료, 그 전까지 평균
        // 1. 음수가 입력될 때까지 반복
        //      1) 정수 입력
        //      2) 음수 판별
        //          음수 -> 반복 종료 / 입력값 평균 계산
        //          양수 -> 입력 횟수 카운트
        // 2. 결과 출력

        int sum = 0, count = 0, x;

        do {
            x = sc.nextInt();

            if (x >= 0) {
                count++;
                sum += x;
            }
        } while (x >= 0); // 음수 입력시 반복 종료

        // 결과 출력
        if (count > 0) {
            double average = (double) sum / count;
            System.out.printf("평균: %.2f%n", average);
        } else {
            System.out.println("입력 없음");
        }
    }
}
