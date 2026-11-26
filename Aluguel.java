
import RegraNegocioException;
import StatusAluguel;
import StatusVeiculo;
import TipoAluguel;
import Veiculo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public abstract class Aluguel {
    private int quantidadeDias;
    private String nomeCliente;
    private double valorTotal;
    private StatusAluguel status;
    private final Map<Veiculo, Double> kmRodados = new LinkedHashMap<>();
    private final List<Veiculo> veiculos = new ArrayList<>();
    public Aluguel(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        this.nomeCliente =nomeCliente;
        this.quantidadeDias =quantidadeDias;
        this.valorTotal =valorTotal;
        this.status =status;
    }
    public String getNomeCliente() {
        return nomeCliente;
    }
    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
    public int getQuantidadeDias() {
        return quantidadeDias;
    }
    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }
    public double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
    public StatusAluguel getStatus() {
        return status;
    }
    public void setStatus(StatusAluguel status) {
        this.status = status;
    }
    public List<Veiculo> getVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }
    protected Map<Veiculo, Double> getKmRodados() {
        return Collections.unmodifiableMap(kmRodados);
    }
    public boolean isAtivo() {
        return status == StatusAluguel.ATIVO;
    }
    public void associarVeiculo(Veiculo veiculo) {
        verificarAtivo();
        if (veiculos.contains(veiculo)) {
            throw new RegraNegocioException("O veículo " + veiculo.getPlaca() + "já tem aluguel.");
        }
        if (veiculo.getStatus() != StatusVeiculo.DISPONIVEL) {
            throw new RegraNegocioException("O veículo " + veiculo.getPlaca() + "nao esta disponivel mais.");
        }
        veiculo.setStatus(StatusVeiculo.ALUGADO);
        veiculos.add(veiculo);
        atualizarValorTotal();
    }
    public void finalizar(Map<Veiculo, Double> kmPorVeiculo) {
        verificarAtivo();
        if (veiculos.isEmpty()) {
            throw new RegraNegocioException("Não e possivel finalizar o aluguel sem veiculo.");
        }
        for (Veiculo v : veiculos) {
            Double km = kmPorVeiculo.get(v);
            if (km == null || km < 0) {
                throw new IllegalArgumentException("Quilometragem invalida pro veiculo" + v.getPlaca());
            }
        }
        for (Veiculo v : veiculos) {
            double km = kmPorVeiculo.get(v);
            v.setQuilometragem(v.getQuilometragem() + km);
            v.setStatus(StatusVeiculo.DISPONIVEL);
            kmRodados.put(v, km);
        }
        status = StatusAluguel.FINALIZADO;
        atualizarValorTotal();
    }
    public void cancelar() {
        verificarAtivo();
        for (Veiculo v : veiculos) {
            v.setStatus(StatusVeiculo.DISPONIVEL);
        }
        status = StatusAluguel.CANCELADO;
        valorTotal = 0;
    }
    private void atualizarValorTotal() {
        double somaDiarias = 0;
        for (Veiculo v : veiculos) {
            somaDiarias += v.getValorDiaria();
        }
        valorTotal = (somaDiarias + custoAdicionalPorDia()) * quantidadeDias + calcularCobrancaExtra();
    }
    private void verificarAtivo() {
        if (!isAtivo()) {
            throw new RegraNegocioException("aluguel do" + nomeCliente + " não esta ativo.");
        }
    }
    protected double calcularCobrancaExtra() {
        return 0;
    }
    protected void exibirVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println(" nenhum veículo associado");
            return;
        }
        for (Veiculo v : veiculos) {
            String linha = "  " + v.getPlaca() + " " + v.getModelo() + " (" + v.getTipo() + ")";
            if (kmRodados.containsKey(v)) {
                linha += String.format(", rodou %.0f km", kmRodados.get(v));
            }
            System.out.println(linha);
        }
    }
    protected abstract double custoAdicionalPorDia();
    public abstract TipoAluguel getTipo();
    public abstract void exibirDetalhes();
    public abstract boolean possuiSeguroIncluso();
    @Override
    public String toString() {
        return String.format("%s - %s, %d dia(s), R$ %.2f, %s",
                getTipo(), nomeCliente, quantidadeDias, valorTotal, status);
    }
    
}
