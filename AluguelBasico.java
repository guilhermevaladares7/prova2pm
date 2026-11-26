
import StatusAluguel;
import TipoAluguel;
public class AluguelBasico extends Aluguel {
    private static final int LIMITE_KM_POR_DIA = 100;
    private static final double TAXA_KM_EXCEDENTE = 1.50;
    public AluguelBasico(String nomeCliente, int quantidadeDias) {
        super(nomeCliente, quantidadeDias, 0, StatusAluguel.ATIVO);
    }
    public int getLimiteKmPorVeiculo() {
        return LIMITE_KM_POR_DIA * getQuantidadeDias();
    }
    @Override
    protected double calcularCobrancaExtra() {
        double excedente = 0;
        for (double km : getKmRodados().values()) {
            excedente += Math.max(0, km - getLimiteKmPorVeiculo());
        }
        return excedente * TAXA_KM_EXCEDENTE;
    }
    @Override
    protected double custoAdicionalPorDia() {
        return 0;
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.printf("ate %d km por dia (R$ valor cobrado por km q passar) | seguro esta incluso",
                LIMITE_KM_POR_DIA, TAXA_KM_EXCEDENTE, possuiSeguroIncluso() ? "sim" : "nao");
    exibirVeiculos();
    }
    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
    @Override
    public TipoAluguel getTipo() {
        return TipoAluguel.BASICO;
    }
}
