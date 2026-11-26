
import Aluguel;
import StatusVeiculo;
import TipoAluguel;
import Carro;
import Moto;
import Van;
import Locadora;
import EntradaUsuario;
import Menu;
import java.util.Scanner;
public class PM_Prova2_M {
    public static void main(String[] args) {
        Locadora locadora = new Locadora("Locadora pollos hermanos");
        carregarDadosIniciais(locadora);

        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu(locadora, new EntradaUsuario(scanner));
        menu.iniciar();
        scanner.close();
    }
    private static void carregarDadosIniciais(Locadora locadora) {
        Carro carro = new Carro("RTSGF21", "Honda civic g10", 2021, 149.90, 35200, StatusVeiculo.DISPONIVEL, 4);
        Moto moto = new Moto("WRT6G", "Fazer 250 braba essa", 2021, 119.90, 12800, StatusVeiculo.DISPONIVEL, 500);
        Van van = new Van("GIEU5GH", "Kombi", 2020, 389.90, 14100, StatusVeiculo.DISPONIVEL, 15);
        locadora.cadastrarVeiculo(carro);
        locadora.cadastrarVeiculo(moto);
        locadora.cadastrarVeiculo(van);
        Aluguel basico = locadora.abrirAluguel(TipoAluguel.BASICO, "Pedro Pinto", 3);
        Aluguel executivo = locadora.abrirAluguel(TipoAluguel.EXECUTIVO, "Jesscia Moreira", 2);
        locadora.associarVeiculo(basico, carro);
        locadora.associarVeiculo(executivo, van);
    }
}
