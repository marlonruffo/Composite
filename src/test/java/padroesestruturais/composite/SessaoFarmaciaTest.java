package padroesestruturais.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SessaoFarmaciaTest {

    @Test
    void deveRetornarDescricaoCompletaDaFarmacia() {

        Categoria categoria1 = new Categoria("Medicamentos");

        Categoria categoria2 = new Categoria("Vitaminas e Suplementos");
        Produto prod21 = new Produto("Vitamina C 1g", 29.90, 40);
        categoria2.addItem(prod21);

        Categoria categoria3 = new Categoria("Higiene");
        Produto prod31 = new Produto("Escova Dental", 9.50, 100);
        Produto prod32 = new Produto("Sabonete Antisséptico", 6.90, 80);
        categoria3.addItem(prod31);
        categoria3.addItem(prod32);

        Categoria farmacia = new Categoria("Farmácia Completa");
        farmacia.addItem(categoria1);
        farmacia.addItem(categoria2);
        farmacia.addItem(categoria3);

        SessaoFarmacia sessao = new SessaoFarmacia();
        sessao.setCategoria(farmacia);

        assertEquals(
                "Categoria: Farmácia Completa\n" +
                        "Categoria: Medicamentos\n" +
                        "Categoria: Vitaminas e Suplementos\n" +
                        "Produto: Vitamina C 1g - preço: R$ 29.9 - estoque: 40\n" +
                        "Categoria: Higiene\n" +
                        "Produto: Escova Dental - preço: R$ 9.5 - estoque: 100\n" +
                        "Produto: Sabonete Antisséptico - preço: R$ 6.9 - estoque: 80\n",
                sessao.getDescricaoCompleta()
        );
    }

    @Test
    void deveRetornarExcecaoFarmaciaSemCategoria() {
        try {
            SessaoFarmacia sessao = new SessaoFarmacia();
            sessao.getDescricaoCompleta();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Farmácia sem categorias definidas", e.getMessage());
        }
    }
}
