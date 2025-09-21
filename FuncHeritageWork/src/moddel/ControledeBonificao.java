/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package moddel;

/**
 *
 * @author Nathan
 */
public class ControledeBonificao {
    double totaldeBonificacoes;

    public ControledeBonificao(double totaldeBonificacoes) {
        this.totaldeBonificacoes = totaldeBonificacoes;
    }

    public double getTotaldeBonificacoes() {
        return totaldeBonificacoes;
    }

    public void setTotaldeBonificacoes(double totaldeBonificacoes) {
        this.totaldeBonificacoes = totaldeBonificacoes;
    }
    
    
    
    public void registra(Funcionario f){
        this.totaldeBonificacoes += f.getBonificacao();
        System.out.println("Nome do Funcionario:" + f.Nome);
        System.out.println("Bonificacao:" + f.getBonificacao());
    }
}
