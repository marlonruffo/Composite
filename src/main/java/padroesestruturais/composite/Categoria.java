package padroesestruturais.composite;

import java.util.ArrayList;
import java.util.List;

public class Categoria extends ItemFarmaceutico {

    private List<ItemFarmaceutico> itens;

    public Categoria(String descricao) {
        super(descricao);
        this.itens = new ArrayList<>();
    }

    public void addItem(ItemFarmaceutico item) {
        this.itens.add(item);
    }

    @Override
    public String getConteudo() {
        String saida = "Categoria: " + this.getDescricao() + "\n";
        for (ItemFarmaceutico item : itens) {
            saida += item.getConteudo();
        }
        return saida;
    }
}
