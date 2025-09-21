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
public class Banco {
   
    protected ArrayList<Conta> conta = new ArrayList();
 
    
    public void ContaC(Conta c){
        conta.add(c);
    }
    
    public int getTotalContas(){
        return conta.size();
    }
    
   
        
    
}

