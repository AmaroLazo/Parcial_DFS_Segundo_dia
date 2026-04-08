package com.example.parcialformab.service;




import org.springframework.data.domain.*;


import com.example.parcialformab.dto.PedidoResponse;
import com.example.parcialformab.dto.pedidoRequest;


public interface PedidoService {

    PedidoResponse crearPedido(pedidoRequest request);
    
    Page<PedidoResponse> listarPedidos(Pageable pageable);
    PedidoResponse buscarId(long id);
    void eliminarPedido(long id);
    PedidoResponse actualizarPedido(Long id, pedidoRequest request);
    Page<PedidoResponse> listarActivo(Pageable pageable);
    PedidoResponse buscarRutCliente(String rutCliente);


}
