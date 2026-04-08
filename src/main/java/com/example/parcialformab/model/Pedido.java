package com.example.parcialformab.model;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Pedidos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    
    @Column(nullable = false, length = 100)
    
    private String nombreCliente;

    @Column(nullable = false, length = 12)
    private String rutCliente;


    @Column(nullable = false)
    private boolean activo;

    
    @Column(nullable = false)
    private LocalDateTime fechaPedido;/* =LocalDateTime.now();*/

    
    @Column(nullable = false)
    private Double montoTotal;

    
    @Column(nullable = false)
    private String producto;

@PrePersist
 protected void onCreate(){
    this.fechaPedido=LocalDateTime.now();
 }

}
