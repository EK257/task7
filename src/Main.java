import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите число a");
        double a = sc.nextDouble();

        System.out.println("Введите число b");
        double b = sc.nextDouble();

        Calculator calculator = new Calculator(new Adder());
        System.out.println("Результат сложения a и b: " + calculator.calc(a,b));

        calculator = new Calculator(new Subtractor());
        System.out.println("Результат вычитания a и b: " + calculator.calc(a,b));

        calculator = new Calculator(new Multiplier());
        System.out.println("Результат умножения a и b: " + calculator.calc(a,b));

        calculator = new Calculator(new Divider());
        System.out.println("Результат деления a и b: " + calculator.calc(a,b));
    }
}

