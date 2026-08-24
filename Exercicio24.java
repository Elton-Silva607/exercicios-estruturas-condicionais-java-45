package ExerciciosEstruturasCondicionais;

public class Exercicio24 {
    public static void main(String[] args) {
        double temperatura = 36;
        if (temperatura < 15){
            System.out.println("Frio");
        } else if (temperatura <= 15) {
            System.out.println("Agradavel");
        } else if (temperatura <= 26) {
            System.out.println("Quente");
        }else{
            System.out.println("Muito quente");
        }
    }
}
