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
public class Cliente {
    
 @Id
        @GeneratedValue
        (strategy = GenerationType.IDENTITY)
 private Long id;

 private String nome;
 private String telefone;
 private String instagram;
 
 public long getid() {
     return id;
 }
 public String getNome() {
     return nome;
 }
 public String getTelefone() {
     return telefone;
 }
 public String getInstagram() {
     return instagram;
 }
 public void setnome(String nome) {
    this.nome=nome;
}
public void settelefone(String telefone) {
    this.telefone=telefone;
}
public void setInstragram(String instagram) {
    this.instagram=instagram;
}
}


    

