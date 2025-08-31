import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cafeteria cafeteria = new Cafeteria();

        // criando
        Bebida cafe = new Bebida(1, "Café", 5.0, 10, 200);
        Comida bolo = new Comida(2, "Bolo de Chocolate", 8.0, 5, List.of("Chocolate", "Farinha", "Açúcar"));
        //adcionando
        cafeteria.adicionarProduto(cafe);
        cafeteria.adicionarProduto(bolo);

        try {
            //teste da valida
            cafeteria.realizarVenda("Café", 2);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            // teste do inexistente
            cafeteria.realizarVenda("Suco de Laranja", 1);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            // teste do quantidade inválida
            cafeteria.realizarVenda("Bolo de Chocolate", -1);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            // teste do estoque insuficiente
            cafeteria.realizarVenda("Bolo de Chocolate", 10);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
