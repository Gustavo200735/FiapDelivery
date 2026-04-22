package classeMae;

public class Pacote {

    private String codigo;
    private double pesoPacote;
    private String status;

    public void definirStatus(String novoStatus) {
        if ("Pendente".equals(novoStatus) || "Entregue".equals(novoStatus)) {
            status = novoStatus;
        } else {
            System.out.println("Status inválido");
        }
    }

    public void definirPeso(double novoPeso) {
        if (novoPeso > 0) {
            pesoPacote = novoPeso;
        } else {
            System.out.println("Peso inválido");
        }
    }

    public void definirCodigo(String novoCodigo) {
        if (novoCodigo != null && !novoCodigo.isEmpty()) {
            codigo = novoCodigo;
        } else {
            System.out.println("Código inválido");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getStatus() {
        return status;
    }

    public double getPeso() {
        return pesoPacote;
    }
}