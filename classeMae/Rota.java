package classeMae;

public class Rota {

    public Rota(Veiculos v, Pacote p) {
        String codigo = p.obterCodigoDeEnvio();
        String placa = v.placaAtual();
        System.out.println("Pacote " + codigo + " transportado pelo veículo " + placa);
    }

}