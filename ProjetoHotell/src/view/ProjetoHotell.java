/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;
import Model.Hospede;
import java.util.Scanner;

/**
 *
 * @author Nathan
 */
public class ProjetoHotell {


    public static void main(String[] args) {
        Hospede Hosp;
        Scanner s = new Scanner(System.in);
        System.out.println("Digite o Nome do hospede");
        String nome = s.nextLine();
        System.out.println("Possui desconto?");
        String dis = s.nextLine();
        System.out.println("Digite o Quarto Do Hospede");
        int quart = s.nextInt();
        System.out.println("Digite o numero de noites");
        int numN = s.nextInt();
        
        Hosp = new Hospede(nome,quart,numN);
       
        
        
        if ("s".equals(dis)){
            Hosp.setFatura(Hosp.CalculoReserva(dis)); 
        }else{
            Hosp.setFatura(Hosp.CalculoReserva());
        }
        
        Hosp.exibir();
    }
    
}
