package com.test.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.entity.Product;
import com.test.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;
	
	 @GetMapping("/")
	 public String home(Model model) {
	        model.addAttribute("product",productService.getAllProducts());		 
	        return "index"; 
	  }
	 @GetMapping("/products/add")
	 public String addProduct(Model model)
	 {
		 model.addAttribute("product",new Product());
		 return "add_product";
	 }
	  @PostMapping("/products/save")
	   public String saveProduct(@ModelAttribute Product product) {
	   productService.saveProduct(product);
	      
	    return "index";
	   }
	  @GetMapping("/products/delete/{id}")
	  public String deleteProduct(@PathVariable Long id) {
	      productService.deleteProductById(id);
	      return "index";
	  }
	 
	  @GetMapping("/products/update/{id}")
	  public String updateProduct(@PathVariable Long id,Model model) {
		  Product product = productService.getProductById(id);
	      model.addAttribute("product", product);
		 
	      return "update";
	  }
	  @PostMapping("/products/update")
	   public String updateProduct(@ModelAttribute Product product) {
	       try {
	           productService.updateProduct(product);
	       } catch (Exception e) {
	           e.printStackTrace();
	       }

	       return "index";
	   }
	 
	 
	 
}
