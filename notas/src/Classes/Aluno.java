/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;


public class Aluno {
    private String Nome;
    private float Nota1;
    private float Nota2;

    //Constructor
public Aluno(String nome,float nota1,float nota2){

this.Nome = nome;
this.Nota1 = nota1;
this.Nota2 = nota2;
}

public float calcMedia(){
    float media = (Nota1 + Nota2)/2;
    return media;
}

public void IsApproved(){
    if (calcMedia()>6) {
        System.out.println("O Aluno esta Aprovado");
    } else {
        System.out.println("O Aluno esta reprovado");
    }
}

public void ShowResults(){
    System.out.println("Aluno:" + Nome);
    System.out.println("Media:" + calcMedia());
    IsApproved();
    
}
}


