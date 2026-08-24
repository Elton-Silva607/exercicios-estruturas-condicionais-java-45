package ExerciciosEstruturasCondicionais;

public class Exercicio23 {
    public static void main(String[] args) {
        double salario = 2000;
        if (salario <= 1500){
            System.out.println("Salario baixo");
        } else if (salario <= 3000) {
            System.out.println("Salario medio");
        } else if (salario <= 7000) {
            System.out.println("Salario bom");
        }else {
            System.out.println("Salario alto");
        }
    }
}
