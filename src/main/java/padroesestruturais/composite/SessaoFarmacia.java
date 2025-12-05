package padroesestruturais.composite;

public class SessaoFarmacia {

    private ItemFarmaceutico categoriaRaiz;

    public void setCategoria(ItemFarmaceutico categoriaRaiz) {
        this.categoriaRaiz = categoriaRaiz;
    }

    public String getDescricaoCompleta() {
        if (this.categoriaRaiz == null) {
            throw new NullPointerException("Farmácia sem categorias definidas");
        }
        return this.categoriaRaiz.getConteudo();
    }
}
