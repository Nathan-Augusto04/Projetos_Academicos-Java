/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nathan
 */
public class Fatura {
    private String Numero;
    private String Description;
    private int Amount;
    private double ItemPrice;
    

    public String getNumero() {
        return Numero;
    }

    public void setNumero(String Numero) {
        this.Numero = Numero;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public int getAmount() {
        return Amount;
    }

    public void setAmount(int Amount) {
        this.Amount = Amount;
    }

    public double getItemPrice() {
        return ItemPrice;
    }

    public void setItemPrice(double ItemPrice) {
       if(ItemPrice > 0){
               this.ItemPrice = ItemPrice;
       }else{
           this.ItemPrice = 0.0;
       }
    }
    
    public double getTotalFatura(){
        double value;
        value = ItemPrice * Amount;
        
        if (value < 0){
            value = 0;
        }
        return value;
    }
    
    public void exibir(){
        System.out.println("Numeo de Serie:" + Numero);
        System.out.println("Quantidade Comprada: " + Amount);
        System.out.println("Descricao do Item: "+ Description);
        System.out.println("Valor a ser Pago" + getTotalFatura());
    }
    
    
    
}
