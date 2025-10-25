package com.puebla.compras.controller;
import com.puebla.compras.clases.Compra;
import com.puebla.compras.repository.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compras")
@CrossOrigin("*")
public class ProductoController {

    private final ProductoRepositorio productoRepositorio;

    @Autowired
    public ProductoController(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @PostMapping()
    public Compra guardarProducto(@RequestBody Compra producto) {
        return productoRepositorio.save(producto);
    }

    @GetMapping()
    public List<Compra> obtenerTodosLosProductos() {
        return productoRepositorio.findAll();
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoRepositorio.deleteById(id);
    }
}
