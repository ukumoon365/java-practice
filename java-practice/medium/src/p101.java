import java.util.Scanner;

public class p101 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 같은 값 연속 3회
        // 1. 같은 값이 3번 나올 때 까지 반복
        //      1) 정수 입력
        //      2) 전 입력과 같은 값인지 비교
        //      3) 연속 3회 같은 숫자일 시 반복 종료

        int prev = Integer.MIN_VALUE;
        int streak = 0;

        while (streak < 3) {
            int num = sc.nextInt();

            if (num == prev) {
                streak++;
            } else {
                streak = 1;
                prev = num;
            }
        }
        // 종료 출력
        System.out.println("종료");

        sc.close();
    }
}
