/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.mercado.model;

/**
 *
 * @author DAVIDEOLIVEIRAALVES
 */
public class Produto {
  private int id;
    private String nome;
    private double preco;
    private String setor;

    
  public Produto(String nome, double preco, String setor) {
    this.nome = nome;
    this.preco = preco;
    this.setor = setor;
}
  
  
    public Produto(int id, String nome, double preco, String setor){
    this.id = id;
    this.preco = preco;
    this.nome = nome;
    this.setor = setor;
    }
    
    public int getId(){
    return id;
    }
    
    public void setId(int id){
    this.id = id    ;
    }
     public double getPreco(){
    return preco;
    }
    
    public void setPreco(double preco){
    this.preco = preco    ;
    }
      public String getNome(){
    return nome;
    }
      
        public void setNome(String nome){
    this.nome = nome;
    }
        
        public String getSetor(){
    return setor;
    }
      
        public void setSetor(String setor){
    this.setor = setor;
        }
    
}
