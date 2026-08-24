package ExerciciosEstruturasCondicionais;

public class Exercicio21 {
    public static void main(String[] args) {
        int idade = 30;
        if (idade < 18){
            System.out.println("Criança");
        } else if (idade <18) {
            System.out.println("Adolecente");
        } else if (idade <60) {
            System.out.println("Adulto");
        }else {
            System.out.println("idoso");
        }
    }
}
