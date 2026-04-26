package main;

import java.util.Scanner;

import interfaces.*;
import model.*;

public class Sistema {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Digite o nome: ");
            String nome = sc.nextLine();

             if (nome == null || nome.trim().isEmpty()) {
                throw new IllegalArgumentException("nome nao pode ser vazio!");
            }

            System.out.println("Digite o salario: ");
            double salario = sc.nextDouble();

            if (salario < 0) {
                throw new IllegalArgumentException("Salario nao pode se4er negativo!");
            }

            Funcionario dev = new Desenvolvedor(nome, salario);

            System.out.println("\nFuncionario:" + dev.getNome());
            System.out.println("\nSalario:" + dev.calcularSalario());
            System.out.println("\nBonus:" + ((Bonus) dev).calcularBonus());
        } catch (Exception e){
            System.out.println("Erro:" + e.getMessage());
        }finally {
             sc.close();
            System.out.println("Sistema Finalizado. ");
        }

        
    }
}
