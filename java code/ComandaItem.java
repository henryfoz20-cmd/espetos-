// ComandaItem.java
public class ComandaItem {
    private Espetinho espetinho;
    private int quantidadeSelecionada;

    public ComandaItem(Espetinho espetinho, int quantidadeSelecionada) {
        this.espetinho = espetinho;
        this.quantidadeSelecionada = quantidadeSelecionada;
    }

    public Espetinho getEspetinho() { return espetinho; }
    public int getQuantidadeSelecionada() { return quantidadeSelecionada; }

    public double calcularSubtotal() {
        return espetinho.getPrecoUnitario() * quantidadeSelecionada;
    }

    @Override
    public String toString() {
        return espetinho.getSabor() + " - " + quantidadeSelecionada + " unid - Subtotal: R$" + calcularSubtotal();
    }
}
