
import java.util.List;
import java.util.Scanner;
public class EntradaUsuario {
    private final Scanner scanner;
    public EntradaUsuario(Scanner scanner) {
        this.scanner = scanner;
    }
    public int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números inteiros.");
            }
        }
    }
    public int lerInteiroEntre(String mensagem, int minimo, int maximo) {
        int valor = lerInteiro(mensagem);
        while (valor < minimo || valor > maximo) {
            valor = lerInteiro("Valor inválido, digite entre " + minimo + " e " + maximo + ": ");
        }
        return valor;
    }
    public double lerDecimalPositivo(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = scanner.nextLine().trim().replace(',', '.');
            try {
                double valor = Double.parseDouble(linha);
                if (valor >= 0) {
                    return valor;
                }
                System.out.println("O valor não pode ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }
    public String lerTexto(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo não pode ficar em branco.");
            }
        } while (texto.isEmpty());
        return texto;
}
    public <T> T escolher(List<T> itens, String titulo) {
        if (itens.isEmpty()) {
            System.out.println("Nenhum item disponível para esta operação.");
            return null;
        }
        System.out.println(titulo);
        for (int i = 0; i < itens.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + itens.get(i));
        }
        int escolha = lerInteiroEntre("Número (0 para cancelar): ", 0, itens.size());
        if (escolha == 0) {
            System.out.println("Operação cancelada.");
            return null;
        }
        return itens.get(escolha - 1);
    }
}
