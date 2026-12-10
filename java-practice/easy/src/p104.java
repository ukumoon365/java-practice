import java.util.Scanner;

public class p104 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // target 만나기까지 시도 횟수
        // 1. 정수 입력 / target를 만날 때까지 반복
        //      1) target과 비교
        // 2. 결과 출력

        int target = sc.nextInt();
        int x, count = 0;

        do {
            x = sc.nextInt();
            count++;
        } while( x != target);
        System.out.println("도달");
        System.out.println("시도 횟수: " + count);
    }
}
