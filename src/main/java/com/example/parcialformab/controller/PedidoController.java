package com.example.parcialformab.controller;




import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.parcialformab.service.PedidoService;

import lombok.RequiredArgsConstructor;

import com.example.parcialformab.dto.PedidoResponse;
import com.example.parcialformab.dto.pedidoRequest;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
private final PedidoService pedidoService;

@PostMapping("/crear")
public ResponseEntity <PedidoResponse> crearPedido(@RequestBody  pedidoRequest request){
    PedidoResponse pCreado=pedidoService.crearPedido(request);
    return new ResponseEntity<>(pCreado, HttpStatus.CREATED);
}

@GetMapping("/listar")
public ResponseEntity<Page<PedidoResponse>> listarPedido(Pageable pageable){
    return ResponseEntity.ok(pedidoService.listarPedidos(pageable));

}
@GetMapping("/activos")
public ResponseEntity<Page<PedidoResponse>> listarActivos(Pageable pageable){
    return ResponseEntity.ok(pedidoService.listarActivo(pageable));
}

@GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(pedidoService.buscarId(id));
    }
@GetMapping("/rut/{rutCliente}")

    public ResponseEntity<PedidoResponse> buscarRut(@PathVariable String rutCliente){
        return ResponseEntity.ok(pedidoService.buscarRutCliente(rutCliente));
    }

@PutMapping("/{id}")
public ResponseEntity<PedidoResponse> actualizarPedido(@PathVariable Long id, @RequestBody pedidoRequest request){
    PedidoResponse actualizado = pedidoService.actualizarPedido(id, request);
    return ResponseEntity.ok(actualizado);
}    
@DeleteMapping("/{id}")
public ResponseEntity<Void> eliminarPedido(@PathVariable Long id){
    pedidoService.eliminarPedido(id);
    return ResponseEntity.noContent().build();
}


}
