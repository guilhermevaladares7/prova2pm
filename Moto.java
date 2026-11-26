import Inspecionavel;
import StatusVeiculo;
public class Moto extends Veiculo implements Inspecionavel {
    private static final double INTERVALO_REVISAO_KM = 10000;
    private int cilindrada;
    private final RegistroInspecao inspecao;
    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
                StatusVeiculo status, int cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("A potencia tem q ser kmaior que zero.");
        }
        this.cilindrada = cilindrada;
        this.inspecao = new RegistroInspecao(INTERVALO_REVISAO_KM);
    }
    public int getCilindrada() {
        return cilindrada;
    }
    @Override
    public void realizarInspecao() {
        inspecao.inspecionar(this);
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(this);
        System.out.println("      " + cilindrada + " cilindradas  " + inspecao.resumo()
                + " seguro especial: " + (possuiSeguroEspecial() ? "sim" : "não"));
    }
    @Override
    public boolean possuiSeguroEspecial() {
        return true;
    }
    @Override
    public String getTipo() {
        return "Moto";
    }
}
