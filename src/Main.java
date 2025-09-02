public class Main {
    public static void main(String[] args) {
        IngressoVIP ingressoVIP = new IngressoVIP(200.0, "Estádio Municipal", "15/09/2025", 1, "Área Premium");
        
        System.out.println("=== Ingresso VIP ===");
        System.out.println("Local: " + ingressoVIP.getLocal());
        System.out.println("Data: " + ingressoVIP.getData());
        System.out.println("Lote: " + ingressoVIP.getLote());
        System.out.println("Área VIP: " + ingressoVIP.getAreaVIP());
        System.out.println("Valor Final: R$ " + ingressoVIP.calcularValorFinal());
    }
}
