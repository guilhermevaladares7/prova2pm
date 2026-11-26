import RegraNegocioException;
import Avaliavel;
import Inspecionavel;
import Aluguel;
import RegistroAvaliacoes;
import TipoAluguel;
import Veiculo;
import Locadora;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public class Menu {
    private static final int DIAS_MAXIMO = 365;
    private final Locadora locadora;
    private final EntradaUsuario entrada;
    public Menu(Locadora locadora, EntradaUsuario entrada) {
        this.locadora = locadora;
        this.entrada = entrada;
    }
    public void iniciar() {
        int opcao;
        do {
            mostrarOpcoes();
            opcao = entrada.lerInteiro("escolhe uma opção: ");
            System.out.println();
            try {
                executar(opcao);
            } catch (RegraNegocioException | IllegalArgumentException e) {
                System.out.println("erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }
    private void mostrarOpcoes() {
        System.out.println();
        System.out.println("" + locadora.getNome() + "");
        System.out.println("1 - acossiar veiculo em um algugel");
        System.out.println("2 - Exibir os veiculos");
        System.out.println("3 - exibir os aluguéis");
        System.out.println("4 - Exibir veículos disponíveis");
        System.out.println("5 - Avaliar");
        System.out.println("6 - fazer inspeção");
        System.out.println("7 - Remover veículos em manutenção");
        System.out.println("8 - Abrir novo aluguel");
        System.out.println("9 - Finalizar aluguel");
        System.out.println("10 - Cancelar aluguel");
        System.out.println("11 - Enviar/liberar veículo da manutenção");
        System.out.println("0 - Sair");
    }
    private void executar(int opcao) {
        switch (opcao) {
            case 1 -> associarVeiculoAoAluguel();
            case 2 -> exibirVeiculos(locadora.getVeiculos(), "Nenhum veículo cadastrado.");
            case 3 -> exibirAlugueis();
            case 4 -> exibirVeiculos(locadora.getVeiculosDisponiveis(), "Nenhum veículo disponível no momento.");
            case 5 -> avaliar();
            case 6 -> realizarInspecao();
            case 7 -> removerVeiculosEmManutencao();
            case 8 -> abrirAluguel();
            case 9 -> finalizarAluguel();
            case 10 -> cancelarAluguel();
            case 11 -> alternarManutencao();
            case 0 -> System.out.println("Encerrando o sistema...");
            default -> System.out.println("Opção inválida.");
        }
    }
    private void associarVeiculoAoAluguel() {
        Aluguel aluguel = entrada.escolher(locadora.getAlugueisAtivos(), "Aluguéis ativos:");
        if (aluguel == null) {
            return;
        }
        Veiculo veiculo = entrada.escolher(locadora.getVeiculosDisponiveis(), "Veículos disponíveis:");
        if (veiculo == null) {
            return;
        }
        locadora.associarVeiculo(aluguel, veiculo);
        System.out.println("Veículo " + veiculo.getPlaca() + " associado ao aluguel de " + aluguel.getNomeCliente() + ".");
    }
    private void exibirVeiculos(List<Veiculo> veiculos, String mensagemVazia) {
        if (veiculos.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }
        for (Veiculo v : veiculos) {
            v.exibirDetalhes();
        }
    }
    private void exibirAlugueis() {
        List<Aluguel> alugueis = locadora.getAlugueis();
        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel cadastrado.");
            return;
        }
        for (Aluguel a : alugueis) {
            a.exibirDetalhes();
        }
    }
    private void avaliar() {
        Avaliavel avaliavel = entrada.escolher(locadora.getAvaliaveis(), "O que deseja avaliar?");
        if (avaliavel == null) {
            return;
        }
        int nota = entrada.lerInteiroEntre("Nota (" + RegistroAvaliacoes.NOTA_MINIMA + " a "
                + RegistroAvaliacoes.NOTA_MAXIMA + "): ", RegistroAvaliacoes.NOTA_MINIMA, RegistroAvaliacoes.NOTA_MAXIMA);
        avaliavel.avaliar(nota);
        System.out.println("Avaliação registrada.");
    }
    private void realizarInspecao() {
        Inspecionavel inspecionavel = entrada.escolher(locadora.getInspecionaveis(), "Veículos que podem ser inspecionados:");
        if (inspecionavel == null) {
            return;
        }
        inspecionavel.realizarInspecao();
        System.out.println("Inspeção concluída.");
        System.out.println("  " + inspecionavel);
    }
    private void removerVeiculosEmManutencao() {
        List<Veiculo> removidos = locadora.removerVeiculosEmManutencao();
        if (removidos.isEmpty()) {
            System.out.println("Não há veículos em manutenção para remover.");
            return;
        }
        System.out.println(removidos.size() + " veículo(s) removido(s):");
        for (Veiculo v : removidos) {
            System.out.println("  - " + v.getPlaca() + " " + v.getModelo());
        }
    }
    private void abrirAluguel() {
        TipoAluguel tipo = entrada.escolher(Arrays.asList(TipoAluguel.values()), "Tipo de aluguel:");
        if (tipo == null) {
            return;
        }
        String cliente = entrada.lerTexto("Nome do cliente: ");
        int dias = entrada.lerInteiroEntre("Quantidade de dias: ", 1, DIAS_MAXIMO);
        locadora.abrirAluguel(tipo, cliente, dias);
        System.out.println("Aluguel aberto para " + cliente + ". Use a opção 1 para associar veículos.");
    }

    private void finalizarAluguel() {
        Aluguel aluguel = entrada.escolher(locadora.getAlugueisAtivos(), "Aluguéis ativos:");
        if (aluguel == null) {
            return;
        }
        Map<Veiculo, Double> kmPorVeiculo = new LinkedHashMap<>();
        for (Veiculo v : aluguel.getVeiculos()) {
            kmPorVeiculo.put(v, entrada.lerDecimalPositivo("Km rodados com " + v.getPlaca() + " " + v.getModelo() + ": "));
        }

        locadora.finalizarAluguel(aluguel, kmPorVeiculo);
        System.out.printf("Aluguel finalizado. Valor total: R$ %.2f%n", aluguel.getValorTotal());
    }

    private void cancelarAluguel() {
        Aluguel aluguel = entrada.escolher(locadora.getAlugueisAtivos(), "aluguéis ativos:");
        if (aluguel == null) {
            return;
        }
        locadora.cancelarAluguel(aluguel);
        System.out.println("Aluguel de " + aluguel.getNomeCliente() + " cancelado. Os veículos voltaram a ficar disponíveis.");
    }

    private void alternarManutencao() {
        Veiculo veiculo = entrada.escolher(locadora.getVeiculos(), "veículos cadastrados:");
        if (veiculo == null) {
            return;
        }
        locadora.alternarManutencao(veiculo);
        System.out.println("Veículo " + veiculo.getPlaca() + " agora esta " + veiculo.getStatus() + ".");
    }
}
