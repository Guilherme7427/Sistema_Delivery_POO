package Sistema_Delivery.Applications;

import Sistema_Delivery.Entities.Caixa;
import Sistema_Delivery.Entities.Cliente;
import Sistema_Delivery.Entities.Pagamento;
import Sistema_Delivery.Entities.Produto;

import java.util.IllformedLocaleException;
import java.util.InputMismatchException;
import java.util.Scanner;

//Esse é o menu, tudo que ocorre no sistema
public class Cardapio {
    public void menuPrincipal() {
        Scanner sc = new Scanner(System.in);

        Caixa caixa = new Caixa();
        char a;
        double carrinho = 0.0;

        try {
            System.out.println("EMAIL:");
            String email = sc.nextLine();
            if (Cliente.verificarEmail(email)) {
                System.out.println("SENHA:");
                String senha = sc.nextLine();
                if (Cliente.verificarSenha(senha)) {
                    System.out.println("===== CARDAPIO =====");
                    do {
                        System.out.println("Selecione seu lanche!");
                        System.out.println(
                                "1_Hamburguer" +
                                        "\n 2_Pizza" +
                                        "\n 3_Sushi" +
                                        "\n 4_Cachorro Quente" +
                                        "\n 5_Açaí" +
                                        "\n 6_Sair"
                        );
                        a = sc.next().charAt(0);

                        if (a >= '1' && a <= '5') {

                            //Declarar a resposta do usuario como inteiro para ser usado na verificação
                            int produtoEscolhido = Character.getNumericValue(a);
                            Produto prodSelecionado = Produto.ProdutoAtual(produtoEscolhido);

                            if (prodSelecionado != null) {
                                double preco = prodSelecionado.valorProduto();
                                String nome = prodSelecionado.getNomeProduto();

                                carrinho += preco;

                                System.out.println(nome + " Foi adicionado ao carrinho!");
                            }
                        }
                    } while (a != '6');

                    if (carrinho > 0) {
                        System.out.println("===== ESCOLHA A FORMA DE PAGAMENTO =====");
                        System.out.println(
                                "1_PIX" +
                                        "\n2_CARTAO" +
                                        "\n3_DINHEIRO"
                        );
                        int formaPagamento = sc.nextInt();

                        Pagamento opcao;
                        if (formaPagamento == 1) {
                            opcao = Pagamento.PIX;
                        } else if (formaPagamento == 2) {
                            opcao = Pagamento.CARTAO;
                        } else {
                            opcao = Pagamento.DINHEIRO;
                        }
                        caixa.realizarPagamento(opcao, carrinho);
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro!"+ e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro na digitação" +e.getMessage());
        }
    }
}
