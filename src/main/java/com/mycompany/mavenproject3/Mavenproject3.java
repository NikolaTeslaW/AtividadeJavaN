/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

public class Mavenproject3 {
    public static void main(String[] args) {
        
        String nome = "Nicolas Wasicovichi";

        
        int quantidadeCaracteres = nome.length();
        System.out.println("Quantidade de caracteres: " + quantidadeCaracteres);

        
        String nomeSemEspacos = nome.trim();
        System.out.println("Nome sem espacos: '" + nomeSemEspacos + "'");

        
        String nomeMaiusculo = nome.toUpperCase();
        System.out.println("Nome em maiusculas: " + nomeMaiusculo);

        
        String[] partes = nome.split(" ");
        String primeiroNome = partes[0];
        String sobrenome = partes[1];

        System.out.println("Primeiro nome: " + primeiroNome);
        System.out.println("Sobrenome: " + sobrenome);
    }
}

