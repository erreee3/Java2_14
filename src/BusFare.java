import java.util.Scanner;

public class BusFare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BusCalc calc = new BusCalc();

        System.out.println("年齢を入力してください:");
        int age = scanner.nextInt();

        System.out.println("距離を km 単位で入力してください:");
        double distance = scanner.nextDouble();

        calc.calculateFare(age, distance);

        scanner.close();
    }
}
