import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Scanner;

public class Calculadora {
    static String calcular(String texto) {
        var partes = texto.strip().replace(',', '.').split("\\s+");
        if (partes.length != 3) throw new IllegalArgumentException();
        if (texto.length() > 512 || texto.matches(".*[eE].*")) throw new IllegalArgumentException();
        var a = new BigDecimal(partes[0]);
        var b = new BigDecimal(partes[2]);
        var resultado = switch (partes[1]) {
            case "+" -> a.add(b);
            case "-" -> a.subtract(b);
            case "*" -> a.multiply(b);
            case "/" -> a.divide(b, MathContext.DECIMAL64);
            case "%" -> a.remainder(b);
            default -> throw new IllegalArgumentException();
        };
        return resultado.stripTrailingZeros().toPlainString().replace('.', ',');
    }

    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var historico = new ArrayList<String>();
        System.out.println("Exemplo: 12,5 * 2 | historico | limpar | sair");
        while (entrada.hasNextLine()) {
            var linha = entrada.nextLine().strip();
            switch (linha) {
                case "sair" -> { return; }
                case "historico" -> historico.forEach(System.out::println);
                case "limpar" -> historico.clear();
                default -> {
                    try {
                        var item = linha + " = " + calcular(linha);
                        historico.add(item);
                        System.out.println(item);
                    } catch (ArithmeticException | IllegalArgumentException e) {
                        System.out.println("Conta invalida. Confira os espacos e o divisor.");
                    }
                }
            }
        }
    }
}
