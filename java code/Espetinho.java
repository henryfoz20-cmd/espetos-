// Espetinho.java
public class Espetinho {
    private int id;
    private String sabor;
    private String descricao;
    private int quantidadeDisponivel;
    private double precoUnitario;

    public Espetinho(int id, String sabor, String descricao, int quantidadeDisponivel, double precoUnitario) {
        this.id = id;
        this.sabor = sabor;
        this.descricao = descricao;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.precoUnitario = precoUnitario;
    }

    public int getId() { return id; }
    public String getSabor() { return sabor; }
    public String getDescricao() { return descricao; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public double getPrecoUnitario() { return precoUnitario; }

    public void setQuantidadeDisponivel(int quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    @Override
    public String toString() {
        return id + " - " + sabor + " (" + descricao + ") - Estoque: " 
               + quantidadeDisponivel + " - R$" + precoUnitario;
    }
}
