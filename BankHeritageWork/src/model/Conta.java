/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nathan
 */
public class Conta {
    protected double Saldo;
    protected String Titular;

    public Conta(double saldo,String titular) {
        this.Saldo = saldo;
        this.Titular=titular;
    }

    Conta() {
        }

    public double getSaldo() {
        return Saldo;
    }

    public void setSaldo(double saldo) {
        this.Saldo = saldo;
    }
   
    public void depositar(double valor){
       this.Saldo += valor;
    }

    public String getTitular() {
        return Titular;
    }

    public void setTitular(String Titular) {
        this.Titular = Titular;
    }
    
    public boolean sacar(double valor){
        double saldoinicial = this.Saldo;
         this.Saldo-=valor;
        return Saldo != saldoinicial;
    }
    
    public double atualiza(double taxSelic){
        this.Saldo *= (1+taxSelic);
        return this.Saldo;
    }
}
