package br.com.fiapride.model;

/**
 * Classe que representa um veículo.
 * Demonstra encapsulamento e validação de dados.
 */
public class Veiculo {

    // Atributos privados (encapsulamento)
    private String individuo;
    private String placa;
    private double gas;

    /**
     * Adiciona combustível ao veículo
     * @param v quantidade de combustível a adicionar
     */
    public void adicionar(double v) {
        if (v > 0) {
            gas += v;
        }
    }

    /**
     * Consome combustível do veículo
     * @param v quantidade de combustível a gastar
     */
    public void gasta(double v) {
        if (v > 0 && gas >= v) {
            gas -= v;
        }
    }

    /**
     * Retorna o nome do veículo
     */
    public String getIndividuo() {
        return individuo;
    }

    /**
     * Define o nome do dono
     */
    private void setIndividuo(String individuo) {
        this.individuo = individuo;
    }

    /**
     * Retorna a placa do veículo
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Define a placa do veículo
     */
    private void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * Retorna a quantidade de combustível
     */
    public double getGas() {
        return gas;
    }

    /**
     * Define a quantidade inicial de combustível
     */
    public void setGas(double gas) {
        if (gas >= 0) {
            this.gas = gas;
        }
    }
}
