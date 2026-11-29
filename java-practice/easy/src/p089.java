import java.util.Scanner;

public class p089 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 연/월/일을 연도 시작부터 며칠째로 변환
        // 1. 연, 월, 일 입력
        // 2. 계산
        // 3. 결과 출력

        // 연, 월, 일 입력
        int y = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();

        // 계산 
        int days = (m-1)*30 + d;

        // 결과 출력
        System.out.println(days + "일째");
    }
}