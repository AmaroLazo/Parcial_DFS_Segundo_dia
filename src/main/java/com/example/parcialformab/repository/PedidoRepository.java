package com.example.parcialformab.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import com.example.parcialformab.model.Pedido;



public interface PedidoRepository extends JpaRepository<Pedido,Long>{






    Optional<Pedido> findByRutCliente(String rutCliente);
    Page<Pedido> findByActivoIsTrue(Pageable pageable);


    /*  private Long id;

    
    @Column(nullable = false, length = 100)
    
    private String nombreCliente;

    @Column(nullable = false, length = 12)
    private String rutCliente;


    @Column(nullable = false)
    private boolean activo;

    
    @Column(nullable = false)
    private LocalDateTime fechaPedido;

    
    @Column(nullable = false)
    private Double montoTotal;

    
    @Column(nullable = false)
    private String producto;
}
*/}