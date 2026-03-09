package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        Veiculo v1 = new Veiculo();

        v1.setIndividuo("Carlos");
        v1.setPlaca("ABC-1234");
        v1.setGas(10);

        v1.adicionar(50);
        v1.gasta(30);

        System.out.println(
                "Dono: " + v1.getIndividuo() +
                        " | Placa: " + v1.getPlaca() +
                        " | Gasolina: " + v1.getGas()
        );
    }

}