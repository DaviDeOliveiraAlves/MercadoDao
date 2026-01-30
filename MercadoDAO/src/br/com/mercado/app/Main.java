/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.mercado.app;

/**
 *
 * @author DAVIDEOLIVEIRAALVES
 */
import br.com.mercado.model.Produto;
import br.com.mercado.dao.ProdutoDAO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProdutoDAO dao = new ProdutoDAO();

        System.out.println("Quantos produtos deseja cadastrar?");
        int quantidade = scanner.nextInt();
        scanner.nextLine(); // limpa buffer

        for (int i = 1; i <= quantidade; i++) {

            System.out.println("Digite o nome do produto " + i + ":");
            String nome = scanner.nextLine();

           System.out.println("Digite o preço do produto:");
String precoTexto = scanner.nextLine().replace(",", ".");
double preco = Double.parseDouble(precoTexto);

            System.out.println("Digite o setor do produto " + i + ":");
            String setor = scanner.nextLine();

            Produto produto = new Produto(nome, preco, setor);
            dao.cadastrar(produto);
        }

        System.out.println("\n=== PRODUTOS CADASTRADOS ===");
        dao.listar().forEach(produto -> {
            System.out.println(
                produto.getId() + " - " +
                produto.getNome() + " | R$ " +
                produto.getPreco() + " | Setor: " +
                produto.getSetor()
            );
        });

        scanner.close();
    }
}
