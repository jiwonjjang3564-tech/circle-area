# CircleArea.java 파일 만들기
echo 'import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("반지름을 입력하세요: ");
        double radius = scanner.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.printf("반지름이 %.2f인 원의 넓이는 %.2f입니다.%n", radius, area);
    }
}' > CircleArea.java

