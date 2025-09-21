/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Nathan
 */
public class Hospede {
    private String Name;
    private int NQuarto;
    private int Nnoites;
    private double fatura;
    
    public Hospede(String Name,int Quarto){
        this.Name = Name;
        this.NQuarto = Quarto;
        this.Nnoites = 1;
    }
    
    public Hospede(String Name,int Quarto,int Noites){
        this.Name = Name;
        this.NQuarto = Quarto;
        this.Nnoites = Noites;
    }
    
    public void setFatura(double fatura){
        this.fatura = fatura;
    }
    
     float valorreserv = 150;
    public double CalculoReserva(String sn){
       float valor = valorreserv * Nnoites;
       return valor - (valor*0.10);
    }
    
    public float CalculoReserva(){
       float valor = valorreserv * Nnoites;
       
       return valor;
    }
    
    public void exibir(){
    
        System.out.println("Nome do Hospede: "+Name);
        System.out.println("Numero do Quarto:"+NQuarto);
        System.out.println("Noites:"+Nnoites);
        System.out.println("Conta:"+ fatura);
        
}
}
