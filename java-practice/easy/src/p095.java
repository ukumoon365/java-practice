import java.util.Scanner;

public class p095 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 점수를 학점, GPA 포인트로 변환
        // 1. 점수 입력
        // 2. 점수 분별
        // 3. 학점, 포인트 값 출력

        int score = sc.nextInt();
        String grade = "F";
        double gpa = 0.0;

        // 점수 분별
        if (score >= 90) {
            grade = "A";
            gpa = 4.0;
        } else if (score >= 80) {
            grade = "B";
            gpa = 3.0;
        } else if (score >= 70) {
            grade = "C";
            gpa = 2.0;
        } else if (score >= 60) {
            grade = "D";
            gpa = 1.0;
        }

        // 결과 출력
        System.out.printf("%s (%.1f)%n", grade, gpa);
    }
}
