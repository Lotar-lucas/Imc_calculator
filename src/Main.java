import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Calculator evaluation = new Calculator();

        Scanner input = new Scanner(System.in);

        System.out.print("What is your weight?");
        double weight = Double.parseDouble(input.nextLine());

        System.out.print("How tall are you?");
        double height = Double.parseDouble(input.nextLine());


        evaluation.ImcCalculator(weight, height);
    }
}