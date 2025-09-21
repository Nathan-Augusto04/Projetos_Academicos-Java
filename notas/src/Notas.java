import Classes.Aluno;
import java.util.Scanner;



public class Notas {

   
    public static void main(String[] args) {
       
        Scanner s = new Scanner(System.in);
        String nome;
        float nota1,nota2;
        
        System.out.println("Digite os dados Do Aluno");
        System.out.println("Qual o Nome:");
        nome = s.nextLine();
        System.out.println("Qual a Primeira Nota?:");
        nota1 = s.nextFloat();
        System.out.println("Qual a Segunda Nota?:");
        nota2 = s.nextFloat();
        
        Aluno aluno = new Aluno(nome,nota1,nota2);
        
        aluno.ShowResults();
    }
    
}
