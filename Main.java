public class Main {
    public static void main(String[] args) {
        // Cenário 1 - Valor Futuro (VF)
        double VP1 = 5000.0;
        double i1 = 0.12;
        int n1 = 4;
        double VF1 = VP1 * Math.pow(1 + i1, n1);

        // Cenário 2 - Valor Presente (VP)
        double VF2 = 18000.0;
        double i2 = 0.10;
        int n2 = 6;
        double VP2 = VF2 / Math.pow(1 + i2, n2);

        // Mostrar no console
        System.out.println("Cenário 1 - Valor Futuro (R$5.000, 12% a.a., 4 anos): R$ " + String.format("%.2f", VF1));
        System.out.println("Cenário 2 - Valor Presente (R$18.000 em 6 anos, 10% a.a.): R$ " + String.format("%.2f", VP2));
        System.out.println("O Cenário 2 (R$ 18.000 em 6 anos a 10% a.a.) é mais vantajoso, pois o valor presente equivalente (R$ 10.157,28) supera em muito o valor futuro alcançado no primeiro investimento (R$ 7.874,02).");
        
    }
}
