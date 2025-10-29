package com.murrayjonathan.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.murrayjonathan.apirest.apirest.Repositories.ProductoRepository;
import com.murrayjonathan.apirest.apirest.Entities.Producto;

@RestController
@RequestMapping("/productos") //donde quiere ingresar la url, para ingresar en este caso a productos
public class ProductoController {

    // GET - recibe informacion de un servidor
    // POST - crear producto
    // PUT - actualizar y reemplazar version anterior de un producto
    // PATCH - para actualizar una parte de un producto
    // DELETE - para borrar un producto


    // Inyectar una instancia en el repositorio con spring
    @Autowired
    private ProductoRepository productoRepository;

    // get para traer informacion get all
    @GetMapping
    public List<Producto> getProductos(){
        return productoRepository.findAll(); // trae todos los productos
    }


    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable Long id){ // finById busca por id -- orElseThrow sino lo encuentra
        //manda una exception
        return productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro el producto"));
    }


    // Post para agregar un nuevo recurso
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){ // hay que pasarle un body o json
        return productoRepository.save(producto); //guardamos el body que recibimos
    } 


    // PUT para actualizar
    @PutMapping("{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto detallesProducto) { // como modificamos hace falta pasar el request
         
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro el producto"));

        producto.setNombre(detallesProducto.getNombre());
        producto.setPrecio(detallesProducto.getPrecio());


        return productoRepository.save(producto); //save actualiza en la base de datos

    }

    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id){
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro el producto"));

        productoRepository.delete(producto);
        return " el producto fue eliminado";

    }



}
