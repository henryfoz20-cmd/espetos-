import java.util.ArrayList;
import java.util.List;

public class ComandaService {
    private List<ComandaItem> itens = new ArrayList<>();

    public void adicionarItem(Espetinho espetinho, int quantidade) {
        if (quantidade <= espetinho.getQuantidadeDisponivel()) {
            itens.add(new ComandaItem(espetinho, quantidade));
            espetinho.setQuantidadeDisponivel(espetinho.getQuantidadeDisponivel() - quantidade);
        } else {
            System.out.println("Quantidade indisponível em estoque!");
        }
    }

    public void listarComanda() {
        for (ComandaItem item : itens) {
            System.out.println(item);
        }
    }

    public double calcularTotal(Usuario usuario) {
        double total = 0;
        for (ComandaItem item : itens) {
            total += item.calcularSubtotal();
        }
        return usuario.calcularDesconto(total);
    }
}
