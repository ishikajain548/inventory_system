package com.test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.Product;
import com.test.repository.ProductRepository;

@Service
public class ProductService {
 
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> getAllProducts() {
	    return productRepository.findAll();
	}
    	
	public void saveProduct(Product product) {
	    productRepository.save(product);
	}
	public void deleteProductById(Long id) {
	    productRepository.deleteById(id);
	}
	 public Product getProductById(Long id) {
		    return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		}
	 
	public void updateProduct(Product updatedProduct) {
	    Product existingProduct = productRepository.findById(updatedProduct.getId())
	        .orElseThrow(() -> new RuntimeException("Product not found"));

	    existingProduct.setName(updatedProduct.getName());
	    
	    existingProduct.setPrice(updatedProduct.getPrice());
	    existingProduct.setQuantity(updatedProduct.getQuantity());
	    existingProduct.setDescription(updatedProduct.getDescription());
	 
	    productRepository.save(existingProduct);
	}
}
