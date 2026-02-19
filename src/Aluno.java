import java.util.Scanner;

public class Aluno {
    //Atributos ou prioridades ou variaveis de instância
    String nome;
    String curso;
    int rm;
    double nota1;
    double nota2;

    public double calcularMedia() {
        //Variavel LOCAL
        double media = (nota1 + nota2) / 2;
        return media;
    }

    public String status (){
        if (calcularMedia() >= 6){
            return "Aprovado";
        }if (calcularMedia() >= 4){
            return  "Exame";
        }
        return "Reprovado";
    }
}

