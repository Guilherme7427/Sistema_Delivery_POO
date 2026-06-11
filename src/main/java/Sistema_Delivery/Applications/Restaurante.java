package Sistema_Delivery.Applications;

import java.util.Scanner;

public class Restaurante {
    static void main(String[] args) {
        Cardapio cardapio = new Cardapio();
        System.out.println("===== BEM VINDO AO RESTAURANTE! =====");
        cardapio.menuPrincipal();
    }
}
