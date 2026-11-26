import StatusAluguel;
import TipoAluguel;

public class AluguelPremium extends Aluguel {
    private static final double SEGURO_POR_DIA = 35.0;
    public AluguelPremium(String nomeCliente, int quantidadeDias) {
        super(nomeCliente, quantidadeDias, 0, StatusAluguel.ATIVO);
    }
    @Override
    protected double custoAdicionalPorDia() {
        return SEGURO_POR_DIA;
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.printf("quilometragem etsa limitada, seguro incluso: %s (R$ %.2f/dia)%n",
                possuiSeguroIncluso() ? "sim" : "nao", SEGURO_POR_DIA);
        exibirVeiculos();
    }
    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }
    @Override
    public TipoAluguel getTipo() {
        return TipoAluguel.PREMIUM;
    }
}
