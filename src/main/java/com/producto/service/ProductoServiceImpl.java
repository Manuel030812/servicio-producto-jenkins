package com.producto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.producto.modelo.Producto;
import com.producto.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {
	
	private final ProductoRepository productoRepository;
	
	

	public ProductoServiceImpl(ProductoRepository productoRepository) {
		super();
		this.productoRepository = productoRepository;
	}



	@Override
	public List<Producto> listarProductos() {
		return productoRepository.findAll();
	}

}
