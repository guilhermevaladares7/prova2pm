
import RegraNegocioException;
import Avaliavel;
import RegistroAvaliacoes;
import StatusAluguel;
import TipoAluguel;
public class AluguelExecutivo extends Aluguel implements Avaliavel {
    private static final double MOTORISTA_POR_DIA = 180.0;
    private final RegistroAvaliacoes avaliacoes;
    public AluguelExecutivo(String nomeCliente, int quantidadeDias) {
        super(nomeCliente, quantidadeDias, 0, StatusAluguel.ATIVO);
            this.avaliacoes = new RegistroAvaliacoes();
    }
    @Override
    public void avaliar(int nota) {
        if (getStatus() != StatusAluguel.FINALIZADO) {
            throw new RegraNegocioException("O aluguel de" + getNomeCliente() + "tem que finalizar para avaliar.");
        }
        avaliacoes.adicionar(nota);
    }
    @Override
    protected double custoAdicionalPorDia() {
        return MOTORISTA_POR_DIA;
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.printf("      quilometragem tem limite | motorista particular (R$ %.2f/dia) | seguro esta incluso: %s | %s%n",
                MOTORISTA_POR_DIA, possuiSeguroIncluso() ? "sim" : "não", avaliacoes.resumo());
        exibirVeiculos();
    }
    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
    @Override
    public TipoAluguel getTipo() {
        return TipoAluguel.EXECUTIVO;
    }
}
