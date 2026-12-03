import java.util.Scanner;

public class p097 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 양수 받을 때까지 반복 입력
        // 1. 양수를 받을 때까지 입력 반복
        // 2. 결과 출력

        int x;

        // 양수를 받을때 까지 반복 while문
        do {
            x = sc.nextInt();
        } while (x <= 0);
        System.out.println("입력값: " + x);
    }
}
