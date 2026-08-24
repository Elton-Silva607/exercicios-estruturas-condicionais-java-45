package ExerciciosEstruturasCondicionais;

public class Exercicio43 {
    public static void main(String[] args) {
        int idade = 20;
        boolean temCarteirinhaEstudante = true;

        if (idade < 12 || temCarteirinhaEstudante) {
            System.out.println("Paga meia");
        } else {
            System.out.println("Paga inteira");
        }
    }
}
