package ExerciciosEstruturasCondicionais;

public class Exercicio16 {
    public static void main(String[] args) {
        double valorCompra = 250;
        if (valorCompra >= 200){
            double valorFinal = valorCompra * 0.90;
            System.out.println("Valor final: R$ " + valorFinal);
        }else {
            System.out.println("Valor original: R$ " + valorCompra);
        }
    }
}
