import java.util.Scanner;

public class p099 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 짝수 입력 받기까지 실패 횟수
        // 1. 무한 반복
        //      1) 정수 입력
        //      2) 짝수 판별
        //          짝수 -> 반복 종료
        //          홀수 -> 반복 및 횟수 카운트
        // 2. 결과 출력

        int x;
        int wrongCount = 0;

        do {
            x = sc.nextInt();

            if (x % 2 != 0) {
                wrongCount++;
            }
        } while (x % 2 != 0); // 짝수일때 반복 종료

        // 결과 출력
        System.out.println("잘못된 입력 횟수: " + wrongCount);
    }
}
