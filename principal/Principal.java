package principal;

import classeMae.Pacote;
import classeMae.Rota;
import classesFilha.Caminhao;

public class Principal {

    public static void main(String[] args) {

        Caminhao c = new Caminhao();
        c.definirPlaca("XYZ9876");
        c.definirCapacidade(1200);

        Pacote p = new Pacote();
        p.definirCodigo("BR123");
        p.definirPeso(8.3);
        p.definirStatus("Entregue");

        new Rota(c, p);
    }
}