package classeMae;

public class Veiculos {

    private double capacidade;
    private String placa;
    private String modelo = "";

    public Veiculos() {
        capacidade = 0;
        placa = "PADRAO";
    }

    public void definirPlaca(String novaPlaca) {
        if (novaPlaca == null || novaPlaca.isEmpty()) {
            System.out.println("Placa inválida");
        } else if ("PADRAO".equals(novaPlaca)) {
            System.out.println("Informe uma placa diferente da padrão");
        } else {
            placa = novaPlaca;
        }
    }

    public void definirCapacidade(double novaCapacidade) {
        if (novaCapacidade > 0) {
            capacidade = novaCapacidade;
        } else {
            System.out.println("Capacidade inválida");
        }
    }

    public double getCapacidade() {
        return capacidade;
    }

    public String getPlaca() {
        return placa;
    }
}