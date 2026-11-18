package br.com.sebrae.bruno.models;

public class Estoque {
    private String nome;
    private int quantidade;
    private double valor_unitario;
    private double valor_total;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValor_unitario() {
        return valor_unitario;
    }

    public void setValor_unitario(double valor_unitario) {
        this.valor_unitario = valor_unitario;
    }

    public double getValor_total() {
        return valor_total;
    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", Quantidade='" + quantidade + '\'' +
                ", Valor Unitário='" + valor_unitario + '\'' +
                ", Valor Total='" + valor_total + '\'' +
                '}';
    }
}
