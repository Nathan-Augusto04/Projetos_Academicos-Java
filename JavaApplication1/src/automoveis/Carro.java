package automoveis;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nathan
 */
public class Carro {
    private String Marca = "";
    private String Modelo  = "";
    private  int Ano = 0;
    
    public Carro(String marca,String modelo,int ano){
        this.Marca = marca;
        this.Modelo = modelo;
        this.Ano = ano;
}
    
            public void exibirmensagem(){
    System.out.println("Detalhes do Veiculo:");
    System.out.println("Marca:" + Marca);
    System.out.println("Modelo:" + Modelo);
    System.out.println("Ano:" + Ano);
}
            
}

