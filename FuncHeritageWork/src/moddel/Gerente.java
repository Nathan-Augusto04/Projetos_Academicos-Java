/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package moddel;

/**
 *
 * @author Nathan
 */
public class Gerente extends Funcionario {
    protected int senha;
    protected int numeroDeFuncGerenciados;

    public Gerente(String Nome, String Cpf, double Salario,int senha,int numeroDeFuncGerenciados) {
        super(Nome, Cpf, Salario);
        this.senha =senha;
        this.numeroDeFuncGerenciados = numeroDeFuncGerenciados;
    }

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }

    public int getNumeroDeFuncGerenciados() {
        return numeroDeFuncGerenciados;
    }

    public void setNumeroDeFuncGerenciados(int numeroDeFuncGerenciados) {
        this.numeroDeFuncGerenciados = numeroDeFuncGerenciados;
    }

    public boolean autentica(int senha){
        boolean setBool = true;
        if(this.senha != senha){
            System.out.println("Senha Incorreta");
            setBool=false;
        }
        return setBool;
}
    
    @Override
    public double getBonificacao(){
        double result;
        result =this.Salario*0.15;
        result+=1000;
    return result;
}
}
