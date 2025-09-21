/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nathan
 */
public class Data {
    
    int Dia;
    int Mes;
    int Ano;

    public Data(int Dia, int Mes, int Ano) {
          if(Dia<= 31){
        this.Dia = Dia;
         }else{
             if(Mes % 2 == 1){
            this.Dia = 30;
             }else if(Mes == 2){
             this.Dia = 28;
             }else{
            this.Dia = 31;
             }
        }
        if(Mes<=12){
        this.Mes = Mes;}else{
        this.Mes = 12;
        }
        
        this.Ano = Ano;
    }

    public int getDia() {
        return Dia;
    }

    public void setDia(int Dia) {
         if(Dia<= 31){
        this.Dia = Dia;
         }else{
             if(Mes % 2 == 1){
            this.Dia = 30;
             }else if(Mes == 2){
             this.Dia = 28;
             }else{
            this.Dia = 31;
             }
        }
        
    }

    public int getMes() {
        return Mes;
    }

    public void setMes(int Mes) {
         if(Mes<=12){
        this.Mes = Mes;
         }
         else{
        this.Mes = 12;
        }
    }

    public int getAno() {
        return Ano;
    }

    public void setAno(int Ano) {
        this.Ano = Ano;
    }
    
    public void displayData(){
        System.out.println(Dia + "/" +Mes+"/" +Ano);
    }
    
    public int calcDia(){
        int soma=0;
        for(int i = (Mes);i >0;i--){
             if(Mes % 2 == 1){
            soma += 30;
             }else if(Mes == 2){
             soma += 28;
             }else{
            soma += 31;
             }
        }
        
     return soma;
    }
    
    public int calcDia(String MesL){
        int MesC=1;
        switch(MesL){
            case "janeiro" -> {
                MesC=1;
            }
            case "fevereiro" -> {
                MesC=2;
            }
            case "marco" -> {
                MesC=3;
            }
            case "abril" -> {
                MesC=4;
            }
            case "maio" -> {
            MesC=5;
            }
            case "junho" -> {
            MesC=6;
            }
            case "julho" -> {
            MesC=7;
            }
            case "agosto" -> {
            MesC=8;
            }
            case "setembro" -> {
            MesC=9;
            }
            case "outubro" -> {
            MesC=10;
            }
            case "novembro" -> {
            MesC=11;
            }
            case "dezembro" -> {
            MesC=12;
            }
        }
        
        int soma=0;
        for(int i = MesC;i >0;i--){
             if(MesC % 2 == 1){
            soma += 30;
             }else if(MesC == 2){
             soma += 28;
             }else{
            soma += 31;
             }
        }
        
     return soma;
    }
}
