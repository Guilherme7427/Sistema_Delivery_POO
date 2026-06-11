package Sistema_Delivery.Entities;

public class Cliente {

    //Variaveis utilizadas para fazer a verificação dos clientes
    private String eMail;
    private String senha;

    public Cliente(String eMail, String senha) {
        this.eMail = eMail;
        this.senha = senha;
    }

    public static Cliente[] clientes = {
            new Cliente("joao.silva@email.com", "João123"),
            new Cliente("mariacosta@email.com", "MaricaC123"),
            new Cliente("felipe_almeida@hotmail.com", "Felipe123")
    };

    public Cliente() {

    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    //Metodo para Fazer a verificação do email
    public  static boolean verificarEmail(String login) {
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i].geteMail().equalsIgnoreCase(login)) {
                return true;
            }
        }
        return false;
    }

    //Metodo para a verificação da senha
    public static boolean verificarSenha(String senhaDigitada) {
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i].geteMail().equalsIgnoreCase(senhaDigitada)) {
                if (clientes[i].getSenha().equals(senhaDigitada)) {
                    return true;
                }
            }
        }
        return false;
    }
}