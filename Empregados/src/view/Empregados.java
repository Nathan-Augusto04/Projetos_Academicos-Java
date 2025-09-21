/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;

import moddel.Empregado;

/**
 *
 * @author Nathan
 */
public class Empregados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Empregado emp1 = new Empregado("Jobilson","Jones",2488);
        Empregado emp2 = new Empregado("Joilson","Mendes",3988.43);
        
        double salAnual1 = emp1.getSalariomensal() * 12;
        double salAnual2 = emp2.getSalariomensal() * 12;
        
        System.out.println("Salario anual de " + emp1.getNome()  + " " + emp1.getSobrenome() + " cerca de " + salAnual1);
        System.out.println("Salario anual de " + emp2.getNome()  + " " + emp2.getSobrenome() + " cerca de " + salAnual2);
        
        double salAnualBonus1 = salAnual1 + (salAnual1 * 0.10);
        double salAnualBonus2 = salAnual2 + (salAnual2 * 0.10);
        
        System.out.println("Salario anual bonificado de " + emp1.getNome()  + " " + emp1.getSobrenome() + " e cerca de " + salAnualBonus1);
        System.out.println("Salario anual bonificado de " + emp2.getNome()  + " " + emp2.getSobrenome() + " e cerca de " + salAnualBonus2);
        
    }
    
}
