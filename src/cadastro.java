import com.pessoa.Pessoa;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class cadastro {
    public static void main(String[] args) {
        String nomeGenerico = "Luan";
        int idadeGenerico = 26;
        System.out.println("Bem-vindo ao sistema de cadastro!\nAgora inscreveremos os seguintes dados:");
        System.out.println("Nome: " + nomeGenerico + "; Idade: " + idadeGenerico);
        System.out.println("Cadastraremos estes dados 10 vezes e uma mensagem será enviada pelo console a cada cadastro.");

        Pessoa pessoa1 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa2 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa3 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa4 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa5 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa6 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa7 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa8 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa9 = new Pessoa(idadeGenerico, nomeGenerico);
        Pessoa pessoa10 = new Pessoa(idadeGenerico, nomeGenerico);

        Set<Pessoa> pessoas = new HashSet<>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        pessoas.add(pessoa4);
        pessoas.add(pessoa5);
        pessoas.add(pessoa6);
        pessoas.add(pessoa7);
        pessoas.add(pessoa8);
        pessoas.add(pessoa9);
        pessoas.add(pessoa10);

        for (Pessoa pessoa: pessoas) {
                System.out.println(pessoa);
        }

        System.out.println("Isto acontece pelo motivo de que criamos um sistema que impede informações duplicadas de serem dois objetos diferentes" +
                "\nSendo assim, dados iguais são tratados como repetidos e não acrescentados a lista de cadastro.");

    }
}
