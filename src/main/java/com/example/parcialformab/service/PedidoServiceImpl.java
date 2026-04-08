package com.example.parcialformab.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.parcialformab.dto.PedidoResponse;
import com.example.parcialformab.dto.pedidoRequest;
import com.example.parcialformab.model.Pedido;
import com.example.parcialformab.repository.PedidoRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository pedidoRepository;


    private PedidoResponse entidadADTo(Pedido pedido){
        return PedidoResponse.builder()
        .id(pedido.getId())
        .nombreCliente(pedido.getNombreCliente())
        .rutCliente(pedido.getRutCliente())
        .activo(pedido.isActivo())
        .fechaPedido(pedido.getFechaPedido())
        .montoTotal(pedido.getMontoTotal())
        .producto(pedido.getProducto())
        .build();}

    
    private Pedido dtoAEntidad(pedidoRequest request){
        Pedido p = new Pedido();
        p.setRutCliente(request.getRutCliente());
        p.setNombreCliente(request.getNombreCliente());
        p.setActivo(request.isActivo());
        p.setMontoTotal(request.getMontoTotal());
        p.setProducto(request.getProducto());
        
        return p;

    }

@Override
    public Page<PedidoResponse>listarPedidos(Pageable pageable){
        Page<Pedido> pPage = pedidoRepository.findAll(pageable);
        return pPage.map(this::entidadADTo);
    }


    
    @Override
    public PedidoResponse crearPedido(pedidoRequest request){
        Pedido p = dtoAEntidad(request);
        Pedido pguardado = pedidoRepository.save(p);
        return entidadADTo(pguardado);

    }



    @Override
    public PedidoResponse buscarId(long id){
        Pedido pedido= pedidoRepository.findById(id)
        .orElseThrow(()->new RuntimeException("No se ha encontrado esta id"));
        return entidadADTo(pedido);
    }
    
    @Override 
    public PedidoResponse actualizarPedido (Long id, pedidoRequest request ){
        Pedido pedido = pedidoRepository.findById(id)
         .orElseThrow(()->new RuntimeException("No se ha encontrado esta id"));
        pedido.setNombreCliente(request.getNombreCliente());
        pedido.setRutCliente(request.getRutCliente());
        pedido.setProducto(request.getProducto());
        pedido.setMontoTotal(request.getMontoTotal());
        return entidadADTo(pedido);

    }

    @Override
    public void eliminarPedido(long id){
        if(!pedidoRepository.existsById(id)){
            throw new RuntimeException("No se ha encontrado");
        }
        pedidoRepository.deleteById(id);
    }


    @Override
    public Page<PedidoResponse> listarActivo(Pageable pageable){
      Page<Pedido> pPage = pedidoRepository.findByActivoIsTrue(pageable);
        return pPage.map(this::entidadADTo);

    }

  @Override
    public PedidoResponse buscarRutCliente(String rutCliente){
        Pedido pedido= pedidoRepository.findByRutCliente(rutCliente)
        .orElseThrow(()->new RuntimeException("No se ha encontrado este rut"));
        return entidadADTo(pedido);}

    /* * 
    private String rutCliente;


  
    private boolean activo;

    

    private String fechaPedido;

    

    private Double montoTotal;


    private String producto; */
    








}  











