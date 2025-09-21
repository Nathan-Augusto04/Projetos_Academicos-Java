/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlller;


public class Funcionario {
    
    private String Nome;
    private String Cargo;
    private float SalarioB;
    private float Salario;
    
    public Funcionario(String nome, float salario){
        this.Nome = nome;
        this.Cargo = "Undefined";
        this.SalarioB = salario;
    }
    
    public Funcionario(String nome,String cargo, float salario){
        this.Nome = nome;
        this.Cargo = cargo;
        this.SalarioB = salario;
    }
    
    public float CalcBonus(String sn){
        
        Salario = (float) (SalarioB +(SalarioB * 0.15));
        
        return Salario;   
    }
    
    public float CalcBonus(){
        
        Salario = (float) SalarioB;
        
        return Salario;   
    }
    
    
    public void Exibir(){
        
        System.out.println("Nome do Funcionario:" + Nome);
        System.out.println("Salario do Funcionario:" + Salario);
        System.out.println("Cargo do Funcionario:" + Cargo);
        
    }
    
}
