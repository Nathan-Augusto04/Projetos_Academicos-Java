/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Nathan
 */
public class Produto {
    private float Preco;
    private int Qtd;

    public float getPreco() {
        return Preco;
    }

    public void setPreco(float Preco) {
        this.Preco = Preco;
    }

    public int getQtd() {
        return Qtd;
    }

    public void setQtd(int Qtd) {
        this.Qtd = Qtd;
    }
    
public void calcPrice(){
    float finalPrice = Preco * Qtd;
    System.out.printf("O preco do Produto é: %2f",finalPrice);
}
    
}
