package ExerciciosEstruturasCondicionais;

public class Exercicio45 {
    public static void main(String[] args) {
        double valorCompra = 450;

        double desconto;

        if (valorCompra <= 100) {
            desconto = 0;
        } else if (valorCompra <= 300) {
            desconto = 0.05;
        } else if (valorCompra <= 500) {
            desconto = 0.10;
        } else {
            desconto = 0.15;
        }

        double valorDesconto = valorCompra * desconto;
        double valorFinal = valorCompra - valorDesconto;

        System.out.println("Valor original: R$ " + valorCompra);
        System.out.println("Desconto: " + (desconto * 100) + "%");
        System.out.println("Valor do desconto: R$ " + valorDesconto);
        System.out.println("Valor final: R$ " + valorFinal);
    }
}
