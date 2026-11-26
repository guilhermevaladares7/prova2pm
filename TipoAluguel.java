
public enum TipoAluguel {
    BASICO("Básico"),
    PREMIUM("Premium"),
    EXECUTIVO("Executivo");

    private final String descricao;

    TipoAluguel(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
