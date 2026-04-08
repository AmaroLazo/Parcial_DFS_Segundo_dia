package com.example.parcialformab.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class pedidoRequest {

    private String nombreCliente;
    private String rutCliente;
    private boolean activo ;
    private Double montoTotal;
    private String producto;


    /*    private Long id;
    private String nombreClient;
   
    private String rutCliente;


  
    private boolean activo;

    

    private String fechaPedido;

    

    private Double montoTotal;

 */
}

/*
    {
        "nombreCliente": "pepe",
        "rutCliente": "123345677",
        "activo": true,
        "montoTotal": 12000,
        "producto" : "papas"

    } */