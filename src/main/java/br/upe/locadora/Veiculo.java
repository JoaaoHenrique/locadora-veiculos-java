package br.upe.locadora;

public abstract class Veiculo {

    private String placa;
    private double valorDiaria;

    // Método construtor
    public Veiculo(String placa, double valorDiaria) {
        this.placa = placa;
        this.valorDiaria = valorDiaria;
    }

    //Método Valor locacao
    public abstract double calcularValorLocacao(int dias);

    //getter placa
    public String getPlaca() {
        return this.placa;
    }
    //getter valor diaria

    public double getValorDiaria() {
        return this.valorDiaria;
    }
}
