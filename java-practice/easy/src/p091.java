import java.util.Scanner;

public class p091 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 섭씨, 화씨 양방향 변환
        // 1. 모드, 온도 입력
        // 2. 모드 판별
        //      1) 모드에 따른 결과 출력

        int mode = sc.nextInt();
        double temp = sc.nextDouble();
        
        // 모드 판별 if문
        if (mode == 1) {
            // 섭씨를 화씨로 변환
            double f = temp * 9 / 5 + 32;
            System.out.printf("%.1f°C = %.1f°F%n", temp, f);
        } else if (mode == 2) {
            // 화씨를 섭씨로 변환
            double c = (temp - 32) * 5 / 9;
            System.out.printf("%.1f°F = %.1f°C%n", temp, c);
        }
    }
}
