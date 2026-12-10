import java.util.Scanner;

public class p103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // N 개 중 [1,100] 유효값 평균
        // 1. N번 반복
        //      1) 1~100범위면 누적합 및 횟수 카운트
        // 2. 카운트가 0이상이면 평균 출력 아니면 유효값 없음 출력

        int n = sc.nextInt();
        int sum = 0, count = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num >= 1 && num <= 100){
                sum += num;
                count++;
            }
        }

        if (count > 0) {
            double average = (double) sum / count;
            System.out.printf("평균: %.2f", average);
        } else {
            System.out.println("유효값 없음");
        }
    }
}