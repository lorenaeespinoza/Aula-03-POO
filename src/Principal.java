import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Aluno a = new Aluno();
        Scanner sc = new Scanner(System.in);

        System.out.println("RM: ");
        a.rm = sc.nextInt();
        System.out.println("Nome: ");
        a.nome = sc.next();
        System.out.println("Curso: ");
        a.curso = sc.next();
        System.out.println("Nota 1:");
        a.nota1 = sc.nextDouble();
        System.out.println("Nota 2: ");
        a.nota2 = sc.nextDouble();


        System.out.println("média = "+a.calcularMedia());
        System.out.println("Situação = " +a.status());
    }
}
