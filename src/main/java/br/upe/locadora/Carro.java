package br.upe.locadora;

public class Carro extends Veiculo {

    //private int quantidadePortas;

    public Carro(String placa, double valorDiaria, int quantidadePortas) {
        super(placa, valorDiaria);
        //this.quantidadePortas = quantidadePortas;
    }

    public double calcularValorLocacao(int dias) {
        return getValorDiaria() * dias;
    }
        

}
