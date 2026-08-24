package ExerciciosEstruturasCondicionais;

public class Exercicio14 {
    public static void main(String[] args) {
        boolean email = true;
        boolean senha = true;
            if (email && senha){
            System.out.println("Login realizado com sucesso.");
        }else {
            System.out.println("Email ou senha inválidos.");
        }
    }
}
