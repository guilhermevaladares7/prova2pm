import Avaliavel;
import Inspecionavel;
import RegistroAvaliacoes;
import StatusVeiculo;

public class Van extends Veiculo implements Avaliavel, Inspecionavel {
    private static final double INTERVALO_REVISAO_KM = 15000;
    private int maxPassageiros;
    private final RegistroAvaliacoes avaliacoes;
    private final RegistroInspecao inspecao;
    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,StatusVeiculo status, int maxPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        if (maxPassageiros <= 0) {
            throw new IllegalArgumentException("a quantidade tem que ser maior que zero");
        }
        this.maxPassageiros = maxPassageiros;
        this.avaliacoes = new RegistroAvaliacoes();
        this.inspecao = new RegistroInspecao(INTERVALO_REVISAO_KM);
    }
    public int getMaxPassageiros() {
        return maxPassageiros;
    }
    @Override
    public void avaliar(int nota) {
        avaliacoes.adicionar(nota);
    }
    @Override
    public void realizarInspecao() {
        inspecao.inspecionar(this);
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.println(" até " + maxPassageiros + " passageiros  " + avaliacoes.resumo() + "  "
                + inspecao.resumo() + " seguro especial: " + (possuiSeguroEspecial() ? "sim" : "não"));
    }
    @Override
    public boolean possuiSeguroEspecial() {
        return true;
    }
    @Override
    public String getTipo() {
        return "van";
    }
}
