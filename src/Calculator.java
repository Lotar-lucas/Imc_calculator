public class Calculator {

    public void ImcCalculator (double weight, double height ) {
        double imc = weight / Math.pow(height, 2);

        StringBuilder phrase = new StringBuilder();

        phrase.append("Your IMC is: ").append(imc);
        System.out.println(phrase.toString());
    }
}
