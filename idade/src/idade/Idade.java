
package idade;

import java.util.Scanner;

/**
 *
 * @author Nathan
 */
public class Idade {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int Idade = 0;
        Scanner s = new Scanner(System.in);
        
        System.out.println("Digite Sua idade por favor");
        Idade = s.nextInt();
        
        if(Idade <= 10){
            System.out.println("Classificação: Criança");
        }else if(Idade >10 && Idade < 18){
            System.out.println("Classificação: Adolescente");
        }else if(Idade >=18 && Idade < 60){
            System.out.println("Classificação :Adulto");
        }else{
            System.out.println("Classificação: Idoso");
        }
        
        System.out.println("Proximos aniversarios");
        for(int i=1; i<6;i++){
            int Aniversarios = Idade + i;
            System.out.println("Aniversario Segunte" + Aniversarios);
        }
    }
    
}
