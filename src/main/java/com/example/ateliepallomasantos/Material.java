/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ateliepallomasantos;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Material {
    
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String nome;
 private String categoriatrança;
 private int quantidade;
 private double valorfornecedor;
 private String fornecedor;
 
public Material (String nome, String categoriatrança,String fornecedor){
 this.nome= nome;
 this.categoriatrança= categoriatrança;
 this.fornecedor=fornecedor;
}
public Material(int quantidade){
    this.quantidade=quantidade;
}
public Material(double valorfornecedor){
    this.valorfornecedor=valorfornecedor;
}
public long getId() {
    return id;
}
public String getnome(){
    return nome;
}
public String getcategoriatrança() {
    return categoriatrança;
}
public int getquantidade() {
    return quantidade;
}
public double getvalorfornecedor () {
    return valorfornecedor;
}
public String getfornecedor() {
    return fornecedor;
}
public void setnome(String nome) {
    this.nome=nome;

}
public void setcategoriatrança(String categoriatrança) {
    this.categoriatrança=categoriatrança;
}
public void setquantidade(int quantidade) {
    this.quantidade=quantidade;
}
public void setvalorfornecedor(double valorfornecedor) {
    this.valorfornecedor=valorfornecedor;
}
public void setFornecedor(String fornecedor) {
    this.fornecedor=fornecedor;
}
}



    

