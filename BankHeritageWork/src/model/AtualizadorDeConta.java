/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author Nathan
 */
public class AtualizadorDeConta extends Banco{

  
    public ArrayList getC(){
        ArrayList<Conta> conta1 = new ArrayList();
            for (int i = 0; i < conta.size(); i++) {
            conta1.add(conta.get(i));
        }  
        return conta1;
    }
    
 public void Atualizador(double taxSelic){
     
    ArrayList<Conta>conta1 =  getC();
        for (int i =0;i<conta1.size();i++) {
            System.out.println("Saldo antes da Atualizacao:\n Titular:" + conta1.get(i).Titular +"Saldo: \n" + conta1.get(i).Saldo);
            conta1.get(i).atualiza(taxSelic);
            System.out.println("Saldo apos a Atualizacao:\n Titular:" + conta1.get(i).Titular +"Saldo: \n" + conta1.get(i).Saldo +"\n\n");
        }
 }
 

 }

    

