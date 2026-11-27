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

public class Serviço {
    
@Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long Id;

 private String nome;
 private String tipodetrança;
 private int tempoduraçao;
 private double valorcobrado;
 private double customaterial;
 private String descriçao;
 
 public Serviço (String nome, String tipodetrança,String descriçao){
 this.nome= nome;
 this.tipodetrança= tipodetrança;
 this.descriçao=descriçao;   
 }

public Serviço (int tempoduraçao,double valorcobrado,double customaterial){
 this.tempoduraçao= tempoduraçao;
 this.valorcobrado= valorcobrado;
 this.customaterial=customaterial;
}

public Long getId() {
    return Id;
}

public String getnome() {
    return nome;
}

public String getipodetrança() {
    return tipodetrança;
}

public double getvalorcobrado () {
    return valorcobrado;
}

public double getcustomaterial() {
    return customaterial;
}

public int gettempoduraçao() {
    return tempoduraçao;
}

public String getdescriçao() {
    return descriçao;
}
public void setnome(String nome) {
    this.nome=nome;
}
public void settipodetrança(String tipodetrança) {
    this.tipodetrança=tipodetrança;
}
public void setvalorcobrado(double valorcobrado) {
    this.valorcobrado=valorcobrado;
}
public void setcustomaterial(double customaterial) {
    this.customaterial=customaterial;
}
public void setdescriçao(String descriçao) {
    this.descriçao=descriçao;
}
}







    

