/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import java.util.Scanner;
import moddel.ControledeBonificao;
import moddel.Funcionario;
import moddel.Gerente;
import moddel.Secretaria;

/**
 *
 * @author Nathan
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        Funcionario func1 = new Funcionario("Fracisco","158.695.587-98",1895.65);
        Funcionario func2 = new Funcionario("Genival","258.647.931-98",1895.65);
        Funcionario secretaria1 = new Secretaria("12","Jessica","135.985.689-98",1600.65);
        Funcionario secretaria2 = new Secretaria("16","Francielle","258.698.897-98",1600.65);
        Gerente gerente = new Gerente("Genivaldo Arlindo Nunes","158.896.785-98",5300.00,2020,75);
        
        ControledeBonificao c = new ControledeBonificao(0);
        
        c.registra(func1);
        c.registra(func2);
        c.registra(secretaria1);
        c.registra(secretaria2);
        c.registra(gerente);
        
        System.out.println("Gerente, Digite Sua senha para validação");
       if(gerente.autentica(s.nextInt())){
           System.out.println("Login Confirmado");
           System.out.println("Total de Bonificacoes:" + c.getTotaldeBonificacoes());
       }
    }
    
}
