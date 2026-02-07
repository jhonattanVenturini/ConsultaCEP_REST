package br.com.senai.s042;

import br.com.senai.s042.client.viaCepClient;
import br.com.senai.s042.model.Endereco;

import java.io.IOException;
import java.util.Scanner;

public class Application {
     public static void main(String[] args) throws IOException {
         Scanner sc = new Scanner(System.in);

         System.out.println("digite o seu CEP:");
         String cep = sc.next();

         Endereco endereco = viaCepClient.getEndereco(cep);
         System.out.println("O endereço solicitado é ");
         System.out.println("bairro :" + endereco.getBairro());
         System.out.println("logradouro : " + endereco.getLogradouro());
         System.out.println("unidade :" + endereco.getUnidade());
         System.out.println("Estado :" + endereco.getEstado());
         System.out.println("");
    }

}
