import Avaliavel;
import RegistroAvaliacoes;
import StatusVeiculo;

public class Carro extends Veiculo implements Avaliavel {
    private int quantidadePortas;
    private final RegistroAvaliacoes avaliacoes;
    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,StatusVeiculo status, int quantidadePortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        if (quantidadePortas < 2 || quantidadePortas > 5) {
            throw new IllegalArgumentException("Um carro deve ter entre 2 e 5 portas.");
        }
        this.quantidadePortas = quantidadePortas;
        this.avaliacoes = new RegistroAvaliacoes();
    }
    public int getQuantidadePortas() {
        return quantidadePortas;
    }
    @Override
    public void avaliar(int nota) {
        avaliacoes.adicionar(nota);
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.println("" + quantidadePortas + "portas" + avaliacoes.resumo()
                + "  não precisa de inspeção " + (possuiSeguroEspecial() ? "sim" : "não"));
    }
    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }
    @Override
    public String getTipo() {
        return "Carro";
    }
}
