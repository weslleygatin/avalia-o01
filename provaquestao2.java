import java.util.Scanner;
public class provaquestao2  {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Pede a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Converte Celsius para Fahrenheit usando a fórmula
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Converte Celsius para Kelvin usando a fórmula
        double kelvin = celsius + 273.15;

        // Exibe os resultados na tela
        System.out.println("\n--- Resultados da Conversão ---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        // Fecha o scanner
        scanner.close();
    }
}