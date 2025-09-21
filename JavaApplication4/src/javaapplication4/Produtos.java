/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

import Classes.Produto;
import java.util.Scanner;


public class Produtos {


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Digite o valor e a Quantidade do Produto:");
        System.out.println("Valor:");
        float preco = s.nextFloat();
        System.out.println("Quantidade:");
        int qtd = s.nextInt();
        
        Produto produto = new Produto();
        produto.setPreco(preco);
        produto.setQtd(qtd);
        
        produto.calcPrice();
    }
    
}
