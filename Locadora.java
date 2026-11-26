import RegraNegocioException;
import Avaliavel;
import Inspecionavel;
import Aluguel;
import AluguelBasico;
import AluguelExecutivo;
import AluguelPremium;
import StatusVeiculo;
import TipoAluguel;
import Veiculo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Locadora {
    private final String nome;
    private final List<Veiculo> veiculos = new ArrayList<>();
    private final List<Aluguel> alugueis = new ArrayList<>();

    public Locadora(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void cadastrarVeiculo(Veiculo veiculo) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(veiculo.getPlaca())) {
                throw new RegraNegocioException("Já tem um veículo com a placa " + veiculo.getPlaca() + ".");
            }
        }
        veiculos.add(veiculo);
    }

    public Aluguel abrirAluguel(TipoAluguel tipo, String cliente, int dias) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("faltou o nome do cliente.");
        }
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }
        Aluguel aluguel = switch (tipo) {
            case BASICO -> new AluguelBasico(cliente.trim(), dias);
            case PREMIUM -> new AluguelPremium(cliente.trim(), dias);
            case EXECUTIVO -> new AluguelExecutivo(cliente.trim(), dias);
        };
        alugueis.add(aluguel);
        return aluguel;
    }

    public void associarVeiculo(Aluguel aluguel, Veiculo veiculo) {
        aluguel.associarVeiculo(veiculo);
    }

    public void finalizarAluguel(Aluguel aluguel, Map<Veiculo, Double> kmPorVeiculo) {
        aluguel.finalizar(kmPorVeiculo);
    }

    public void cancelarAluguel(Aluguel aluguel) {
        aluguel.cancelar();
    }

    public void alternarManutencao(Veiculo veiculo) {
        switch (veiculo.getStatus()) {
            case DISPONIVEL -> veiculo.setStatus(StatusVeiculo.MANUTENCAO);
            case MANUTENCAO -> veiculo.setStatus(StatusVeiculo.DISPONIVEL);
            case ALUGADO -> throw new RegraNegocioException("O veículo " + veiculo.getPlaca()
                    + " está alugado e não pode ir para manutenção.");
        }
    }

    public List<Veiculo> getVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    public List<Aluguel> getAlugueis() {
        return Collections.unmodifiableList(alugueis);
    }

    public List<Veiculo> getVeiculosDisponiveis() {
        List<Veiculo> disponiveis = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.getStatus() == StatusVeiculo.DISPONIVEL) {
                disponiveis.add(v);
            }
        }
        return disponiveis;
    }

    public List<Aluguel> getAlugueisAtivos() {
        List<Aluguel> ativos = new ArrayList<>();
        for (Aluguel a : alugueis) {
            if (a.isAtivo()) {
                ativos.add(a);
            }
        }
        return ativos;
    }

    public List<Avaliavel> getAvaliaveis() {
        List<Avaliavel> avaliaveis = filtrarPorTipo(veiculos, Avaliavel.class);
        avaliaveis.addAll(filtrarPorTipo(alugueis, Avaliavel.class));
        return avaliaveis;
    }

    public List<Inspecionavel> getInspecionaveis() {
        return filtrarPorTipo(veiculos, Inspecionavel.class);
    }

    public List<Veiculo> removerVeiculosEmManutencao() {
        List<Veiculo> removidos = new ArrayList<>();
        Iterator<Veiculo> it = veiculos.iterator();

        while (it.hasNext()) {
            Veiculo veiculo = it.next();
            if (veiculo.getStatus() == StatusVeiculo.MANUTENCAO) {
                it.remove();
                removidos.add(veiculo);
            }
        }
        return removidos;
    }

    private <T> List<T> filtrarPorTipo(List<?> origem, Class<T> tipo) {
        List<T> resultado = new ArrayList<>();
        for (Object item : origem) {
            if (tipo.isInstance(item)) {
                resultado.add(tipo.cast(item));
            }
        }
        return resultado;
    }
}
