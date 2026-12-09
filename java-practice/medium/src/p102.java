import java.util.Scanner;

public class p102 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 0 입력 시 합 리셋, -1 종료
        // 1. 정수 입력
        // 2. -1이 입력될 때 까지 반복
        //      1) 입력값 0 판별
        //          1. 0이면 합계내역 초기화
        //          2. 아니면 누적합 계산
        //          3. 정수 입력

        int sum = 0, x;

        do {
            x = sc.nextInt();
            if (x == 0) {
                sum = 0;
            } else if (x != -1) {
                sum += x;
            }
        } while (x != -1);

        // 결과 출력
        System.out.println("합계: " + sum);

        sc.close();
    }
}
