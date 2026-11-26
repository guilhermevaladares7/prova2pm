
import RegraNegocioException;
import StatusVeiculo;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class RegistroInspecao {
    private final double intervaloKm;
    private double kmUltimaRevisao;
    private LocalDate dataUltimaInspecao;

    RegistroInspecao(double intervaloKm) {
        this.intervaloKm = intervaloKm;
    }

    void inspecionar(Veiculo veiculo) {
        if (veiculo.getStatus() == StatusVeiculo.ALUGADO) {
            throw new RegraNegocioException("O veículo " + veiculo.getPlaca() + " está alugado e não pode ser inspecionado agora.");
        }
        dataUltimaInspecao = LocalDate.now();

        if (veiculo.getStatus() == StatusVeiculo.MANUTENCAO) {
            kmUltimaRevisao = veiculo.getQuilometragem();
            veiculo.setStatus(StatusVeiculo.DISPONIVEL);
        } else if (veiculo.getQuilometragem() - kmUltimaRevisao > intervaloKm) {
            veiculo.setStatus(StatusVeiculo.MANUTENCAO);
        }
    }

    String resumo() {
        String revisao = String.format("revisão a cada %.0f km", intervaloKm);
        if (dataUltimaInspecao == null) {
            return "nunca inspecionado, " + revisao;
        }
        return "inspecionado em " + dataUltimaInspecao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ", " + revisao;
    }
}
