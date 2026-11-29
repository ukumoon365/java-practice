import java.util.Scanner;

public class p090 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 인치를 센티미터로 변환
        // 1. inch 입력
        // 2. 계산
        // 3. 결과 출력

        // inch 입력
        double inch = sc.nextDouble();

        // 계산
        double cm = inch * 2.54;

        // 결과 출력
        System.out.printf("%.2f cm%n", cm);
    }
}
