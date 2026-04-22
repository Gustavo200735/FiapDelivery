package classesFilha;

import classeMae.Veiculos;

public class Moto extends Veiculos {

    private boolean possuiBau;

    public void definirBau(boolean valor) {
        possuiBau = valor;
    }

    public boolean isComBau() {
        return possuiBau;
    }
}