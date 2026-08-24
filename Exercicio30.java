package ExerciciosEstruturasCondicionais;

public class Exercicio30 {
    public static void main(String[] args) {
        int tipoCliente = 3;
        double valorCompra = 1000;
        double valorFinal;

        if (tipoCliente == 1) {
            valorFinal = valorCompra;
        } else if (tipoCliente == 2) {
            valorFinal = valorCompra * 0.95;
        } else if (tipoCliente == 3) {
            valorFinal = valorCompra * 0.90;
        } else if (tipoCliente == 4) {
            valorFinal = valorCompra * 0.85;
        } else {
            System.out.println("Tipo de cliente inválido.");
            valorFinal = valorCompra;
        }

        System.out.println("Valor final: R$ " + valorFinal);
    }
}
