package Sistema_Delivery.Entities;

public class Caixa {

    //Metodo para escolher a forma de pagamento puxando o ENUM da classe Pagamento
    public void realizarPagamento(Pagamento opcao, double valor) {
        if (opcao == Pagamento.PIX) {
            System.out.println("Valor total do pedido: R$"+valor+" Chave pix: gw701478@gmail.com");
        } else if (opcao == Pagamento.CARTAO) {
            System.out.println("Valor total do pedido: R$"+valor+" O motoboy ira processar seu pagamento na hora");
        } else if (opcao == Pagamento.DINHEIRO) {
            System.out.println("Valor total do pedido R$: "+valor+" O motoboy ira receber o pagamento na hora");
        }
    }
}
