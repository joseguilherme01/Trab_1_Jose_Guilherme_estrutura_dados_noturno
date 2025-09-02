public class IngressoVIP extends Ingresso {
    private String areaVIP;

    // Construtor
    public IngressoVIP(double valor, String local, String data, int lote, String areaVIP) {
        super(valor, local, data, lote);
        this.areaVIP = areaVIP;
    }

    // Getter e Setter
    public String getAreaVIP() {
        return areaVIP;
    }

    public void setAreaVIP(String areaVIP) {
        this.areaVIP = areaVIP;
    }

    // Implementação do método abstrato
    @Override
    public double calcularValorFinal() {
        return getValor() + 100.0;
    }
}
