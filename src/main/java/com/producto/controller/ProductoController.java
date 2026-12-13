package com.producto.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.producto.modelo.Producto;
import com.producto.service.ProductoService;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

	private final ProductoService productoService;

	public ProductoController(ProductoService productoService) {
		super();
		this.productoService = productoService;
	}
	
	@GetMapping("/listar")
	public List<Producto> listarAllProductos(){
		return productoService.listarProductos();
	}
	
}
