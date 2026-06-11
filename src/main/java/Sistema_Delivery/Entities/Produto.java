package Sistema_Delivery.Entities;

public class Produto extends Cliente {

    //Variaveis para verificar os produtos
    private int idProduto;
    private String nomeProduto;
    private double valorProduto;

    public Produto(int idProduto, String nomeProduto, double valorProduto) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.valorProduto = valorProduto;
    }

    public Produto(String eMail, String senha, int idProduto, String nomeProduto, double valorProduto) {
        super(eMail, senha);
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.valorProduto = valorProduto;
    }

    public static Produto[] produtos = {
            new Produto(1, "Hamburguer", 30.00),
            new Produto(2, "Pizza", 50.00),
            new Produto(3, "Cachorro quente", 15.00)
    };

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public double getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(double valorProduto) {
        this.valorProduto = valorProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    //Metodo para selecionar o produto que o cliente escolheu
    public static Produto ProdutoAtual(int produtoEscolhido) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].getIdProduto() == produtoEscolhido) {
                return produtos[i];
            }
        }
        return null;
    }

    public  double valorProduto() {
        return this.valorProduto;
    }


    @Override
    public String toString() {
        return "Produto escolhido: "+nomeProduto;    }
}