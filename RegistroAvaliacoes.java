import java.util.ArrayList;
import java.util.List;
public class RegistroAvaliacoes {
    public static final int NOTA_MINIMA = 1;
    public static final int NOTA_MAXIMA = 5;
    private final List<Integer> notas = new ArrayList<>();
    public void adicionar(int nota) {
        if (nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            throw new IllegalArgumentException("A nota deve ser entre " + NOTA_MINIMA + " e " + NOTA_MAXIMA + ".");
        }
        notas.add(nota);
    }
    public double media() {
        if (notas.isEmpty()) {
            return 0;
        }
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        return (double) soma / notas.size();
    }
    public String resumo() {
        if (notas.isEmpty()) {
            return "sem avaliações";
        }
        return String.format("média %.1f (%d avaliação(ões))", media(), notas.size());
    }
}
