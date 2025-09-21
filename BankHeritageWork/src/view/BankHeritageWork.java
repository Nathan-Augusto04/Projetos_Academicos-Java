/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import model.AtualizadorDeConta;
import model.Banco;
import model.Conta;
import model.ContaPoupanca;
import model.ContaCorrente;

/**
 *
 * @author Nathan
 */
public class BankHeritageWork {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        
       Conta c1 = new ContaCorrente(1512.36,"João");
       Conta c2 = new ContaPoupanca(2347.86,"Pedro");
       Conta c3 = new ContaCorrente(19812.68,"Luiz");
       Conta c4 = new ContaPoupanca(9487.11,"Richad");
       Conta c5 = new ContaCorrente(10000.00,"Nathan");
       Conta c6 = new ContaPoupanca(15.25,"Matuzael");
       
        AtualizadorDeConta banco = new AtualizadorDeConta();
       
       banco.ContaC(c1);
       banco.ContaC(c2);
       banco.ContaC(c3);
       banco.ContaC(c4);
       banco.ContaC(c5);
       banco.ContaC(c6);
       
        System.out.println("O numero de Contas Cadastradas é: " + banco.getTotalContas() + "Contas");
       
        banco.Atualizador((float) 0.24);
        
        
       
    }
  
    
}
