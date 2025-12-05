package padroesestruturais.composite;

public class Produto extends ItemFarmaceutico {

    private double preco;
    private int quantidade;

    public Produto(String descricao, double preco, int quantidade) {
        super(descricao);
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double getPreco() { return preco; }

    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidade() { return quantidade; }

    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    @Override
    public String getConteudo() {
        return "Produto: " + this.getDescricao()
                + " - preço: R$ " + this.preco
                + " - estoque: " + this.quantidade + "\n";
    }
}
