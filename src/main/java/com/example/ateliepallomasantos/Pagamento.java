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
public class Pagamento {
    
@Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String cliente;
 private String dataatendimento;
 private String serviço;
 private double valorcobrado;
 private double customaterial;
 private double lucroobtido;
  
 public Pagamento (){
}
 
public Pagamento (String cliente, String dataatendimento, String serviço) {
    this.cliente= cliente;
    this.dataatendimento=dataatendimento;
    this.serviço=serviço;
}

public Pagamento (double valorcobrado, double customaterial, double lucroobtido) {
    this.valorcobrado=valorcobrado;
    this.customaterial=customaterial;
    this.lucroobtido=lucroobtido;
} 

public String getcliente () {
    return cliente;
}

public String getdataatendimento() {
    return dataatendimento;
}

public String getserviço () {
    return serviço;
}

public double getvalorcobrado () {
    return valorcobrado;
}

public double getcustomaterial () {
    return customaterial;
}

public double getlucroobtido () {
    return lucroobtido;
}
public void setcliente(String cliente) {
    this.cliente=cliente;
}
public void setdataatendimento(String dataatendimento) {
    this.dataatendimento=dataatendimento;
}
public void setserviço(String serviço) {
    this.serviço=serviço;
}
public void setvalorcobrado(double valorcobrado) {
    this.valorcobrado=valorcobrado;
}
public void setcustomaterial(double customaterial) {
    this.customaterial=customaterial;
}
public void setlucroobtido(double lucroobtido) {
    this.lucroobtido=lucroobtido;
}

}
