/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package moddel;

/**
 *
 * @author Nathan
 */
public class Funcionario {
    protected String Nome;
    protected String Cpf;
    protected double Salario;

    public Funcionario(String Nome, String Cpf, double Salario) {
        this.Nome = Nome;
        this.Cpf = Cpf;
        this.Salario = Salario;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double Salario) {
        this.Salario = Salario;
    }
    
    public double getBonificacao(){
    return Salario*0.10;
}
}
