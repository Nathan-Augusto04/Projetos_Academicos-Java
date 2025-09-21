/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import controlller.Funcionario;
import java.util.Scanner;

/**
 *
 * @author Nathan
 */
public class RHViewerOverload {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Funcionario Funci;
        Scanner s = new Scanner(System.in);
        
        System.out.println("Digite o Nome do Funcionario");
        String Nome = s.nextLine();
        System.out.println("Insira a Função:");
        String Cargo = s.nextLine();
        System.out.println("Possui Bonus? \n\n");
        String sn = s.nextLine();
        System.out.println("Insira o Salario:");
        float Sal  = s.nextFloat();
        Funci = new Funcionario(Nome,Cargo,Sal);
        
        
        if("s".equals(sn)){
            Funci.CalcBonus(sn);
        }else{
            Funci.CalcBonus();
        }
        
        Funci.Exibir();
       
        
    }
    
}
