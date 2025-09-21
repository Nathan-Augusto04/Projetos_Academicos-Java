/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import model.Data;

/**
 *
 * @author Nathan
 */
public class Calendario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Data date = new Data(0,0,0);
        date.setDia(25);
        date.setMes(6);
        date.setAno(2005);
        
        date.displayData();
        
        System.out.println("A quantidade de dias ate o mes Atual e: " + date.calcDia());
        System.out.println("A quantidade de dias ate o mes de abril e: "+ date.calcDia("abril"));
    }
    
}
