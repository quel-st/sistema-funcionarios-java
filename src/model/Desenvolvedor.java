package model;
import interfaces.*;


public class Desenvolvedor extends Funcionario implements Bonus {
    
    public Desenvolvedor(String nome, double salario){
        super(nome, salario);
    }

    public double calcularSalario(){
        return salario;
    }

    public double calcularBonus(){
        return salario * 0.10;
    }



    
}