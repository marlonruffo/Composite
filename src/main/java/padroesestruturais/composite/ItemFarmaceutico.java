package padroesestruturais.composite;

public abstract class ItemFarmaceutico {

    private String descricao;

    public ItemFarmaceutico(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public abstract String getConteudo();
}
