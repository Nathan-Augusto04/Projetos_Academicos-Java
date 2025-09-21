/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import model.Fatura;

/**
 *
 * @author Nathan
 */
public class InfoStore {


    public static void main(String[] args) {
        
        Fatura carregador= new Fatura();
        carregador.setAmount(3);
        carregador.setItemPrice(22.49);
        carregador.setNumero("343314");
        carregador.setDescription("Carregador de celular Xiaomi 43W"); 
        
        carregador.exibir();
        
    }
    
}
