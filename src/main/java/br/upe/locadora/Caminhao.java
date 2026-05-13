package br.upe.locadora;

public class Caminhao extends Veiculo {

    private double capacidadeDeCargaToneladas;

    public Caminhao(String placa, double valorDiaria, double capacidadeDeCargaToneladas) {
        super(placa, valorDiaria);
        this.capacidadeDeCargaToneladas = capacidadeDeCargaToneladas;
    }

    public double calcularValorLocacao(int dias) {
        return (getValorDiaria() * dias) + (this.capacidadeDeCargaToneladas * 50);
    }

}
