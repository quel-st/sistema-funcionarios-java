package model;

import interfaces.*;


public class Gerente extends Funcionario implements Bonus {
    
    public Gerente(String nome, double salario){
        super(nome, salario);
    }

    public double calcularSalario(){
        return salario + 1000;
    }

    public double calcularBonus(){
        return salario * 0.20;
    }

}
