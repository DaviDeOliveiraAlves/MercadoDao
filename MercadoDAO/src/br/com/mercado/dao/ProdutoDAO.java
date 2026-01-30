/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.mercado.dao;

/**
 *
 * @author DAVIDEOLIVEIRAALVES
 */
import br.com.mercado.config.ConnectionFactory;
import br.com.mercado.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public void cadastrar(Produto produto){
    
        String sql = "INSERT INTO produtos (nome, preco, setor) VALUES (?, ?, ?)";
        
        try(Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)){
        stmt.setString(1, produto.getNome());
stmt.setDouble(2, produto.getPreco());
stmt.setString(3, produto.getSetor());

        
        stmt.executeUpdate();
        }catch (Exception e){
        throw new RuntimeException("Erro ao cadastrar produto", e);
        }
    }
    
    public List<Produto> listar() {
    
        String sql = "SELECT id, nome, preco, setor FROM produtos";
        
        List<Produto> produtos = new ArrayList<>();
        try(Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()){
        while(rs.next()){
        int id = rs.getInt("id");
        double preco = rs.getDouble("preco");
        String nome = rs.getString("nome");
          String setor = rs.getString("setor");
        
        Produto produto = new Produto(id, nome, preco, setor);
        
        produtos.add(produto);
        }
        }catch (Exception e){
        throw new RuntimeException ("Erro ao listar produto", e);
        }
        return produtos;
    }
}
