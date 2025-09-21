/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nathan
 */
public class ContaCorrente extends Conta {

    public ContaCorrente(double saldo, String titular) {
        super(saldo, titular);
    }
    
  
    @Override
    public double atualiza(double taxSelic){
        taxSelic*=2;
        this.Saldo =  super.atualiza(taxSelic)- 15;
        return this.Saldo;
    }
    
}
