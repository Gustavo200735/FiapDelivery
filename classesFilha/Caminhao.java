package classesFilha;

import classeMae.Veiculos;

public class Caminhao extends Veiculos {

    private int eixos;

    public void definirEixos(int qtd) {
        if (qtd > 4 && qtd % 2 == 0) {
            eixos = qtd;
        } else {
            System.out.println("Quantidade de eixos inválida");
        }
    }

    public int getEixos() {
        return eixos;
    }
}