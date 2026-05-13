package br.upe.locadora;

public class Main {

    public static void main(String[] args) {
        Carro tt = new Carro("abdfe", 10, 4);
        Caminhao gg = new Caminhao("jidnwch", 20, 30);
        System.out.println( "Valor da diaria:" + tt.getValorDiaria());
        System.out.println( "Valor da diaria:" + gg.getValorDiaria());
    }

}
