import java.util.ArrayList;
import java.util.List;

public class Cafeteria {
    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public Produto buscarProdutoPorNome(String nome) throws ProdutoNaoEncontradoException {
        return produtos.stream()
            .filter(produto -> produto.getNome().equalsIgnoreCase(nome))
            .findFirst()
            .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto não encontrado: " + nome));
    }

    public void realizarVenda(String nomeProduto, int quantidade) throws ProdutoNaoEncontradoException, QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida para venda: " + quantidade);
        }

        Produto produto = buscarProdutoPorNome(nomeProduto);

        if (produto.getEstoque() < quantidade) {
            System.out.println("Estoque insuficiente para vender " + quantidade + " unidades de " + nomeProduto);
            return;
        }

        produto.setEstoque(produto.getEstoque() - quantidade);
        System.out.println("Venda realizada: " + quantidade + "x " + nomeProduto + " por R$" + (produto.getPreco() * quantidade));
    }
}