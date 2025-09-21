/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nathan
 */
public class ContaPoupanca extends Conta{
    
    public ContaPoupanca(double saldo, String titular) {
        super(saldo, titular);
       
    }
    
    @Override
    public double atualiza(double taxSelic){
        taxSelic*=0.75;
        super.atualiza(taxSelic);
        return this.Saldo;
    }
    
}
