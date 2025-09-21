/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package moddel;

/**
 *
 * @author Nathan
 */
public class Secretaria extends Funcionario {
    protected String Ramal;

    public Secretaria(String Ramal, String Nome, String Cpf, double Salario) {
        super(Nome, Cpf, Salario);
        this.Ramal = Ramal;
    }
    
    @Override
    public double getBonificacao(){
        double result;
        result = this.Salario*0.08;
        result+=200;
    return result;
}
}
