import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ComandaService comanda = new ComandaService();

        // Estoque inicial com 6 sabores
        Espetinho frango = new Espetinho(1, "Frango", "Frango temperado com ervas", 20, 5.00);
        Espetinho boi = new Espetinho(2, "Boi", "Carne bovina com alho", 15, 7.00);
        Espetinho queijo = new Espetinho(3, "Queijo Coalho", "Queijo coalho na brasa", 10, 6.50);
        Espetinho porco = new Espetinho(4, "Porco", "Carne suína com especiarias", 12, 6.00);
        Espetinho coracao = new Espetinho(5, "Coração de Frango", "Coração temperado na brasa", 18, 5.50);
        Espetinho vegetariano = new Espetinho(6, "Vegetariano", "Legumes grelhados no espeto", 8, 4.50);

        // Definir usuário
        Usuario usuario;
        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();
        System.out.println("Digite seu email:");
        String email = sc.nextLine();
        System.out.println("Você é VIP? (s/n)");
        String vip = sc.nextLine();
        if (vip.equalsIgnoreCase("s")) {
            usuario = new ClienteVIP(nome, email);
        } else {
            usuario = new Cliente(nome, email);
        }

        int opcao;
        do {
            System.out.println("\n--- MENU COMANDA ---");
            System.out.println("1 - Adicionar Espetinho");
            System.out.println("2 - Listar Comanda");
            System.out.println("3 - Calcular Total");
            System.out.println("0 - Finalizar");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Escolha o espetinho:");
                    System.out.println(frango);
                    System.out.println(boi);
                    System.out.println(queijo);
                    System.out.println(porco);
                    System.out.println(coracao);
                    System.out.println(vegetariano);

                    int escolha = sc.nextInt();
                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();

                    if (escolha == 1) comanda.adicionarItem(frango, qtd);
                    else if (escolha == 2) comanda.adicionarItem(boi, qtd);
                    else if (escolha == 3) comanda.adicionarItem(queijo, qtd);
                    else if (escolha == 4) comanda.adicionarItem(porco, qtd);
                    else if (escolha == 5) comanda.adicionarItem(coracao, qtd);
                    else if (escolha == 6) comanda.adicionarItem(vegetariano, qtd);
                    break;

                case 2:
                    comanda.listarComanda();
                    break;

                case 3:
                    System.out.println("Total da comanda (com desconto se aplicável): R$" + comanda.calcularTotal(usuario));
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}

