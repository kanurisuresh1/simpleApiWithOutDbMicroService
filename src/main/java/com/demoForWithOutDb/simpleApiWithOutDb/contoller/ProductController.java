package com.demoForWithOutDb.simpleApiWithOutDb.contoller;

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

import com.demoForWithOutDb.simpleApiWithOutDb.model.Product;
import com.demoForWithOutDb.simpleApiWithOutDb.service.ProductService;

@RestController
public class ProductController {
	@Autowired
	ProductService service; 
	
   @GetMapping("/product")
    public List<Product> getProducts() {
	 return service.getProduct(); 
   }
   
   @GetMapping("/product/{prodId}")
   public Product getProductsById(@PathVariable int prodId) {
			 return service.getProductsById(prodId); 
    }
	
	@PostMapping("/product")
	public void addProduct(@RequestBody Product prod){
		service.addProduct(prod);
	}
	
	@PutMapping("/product")
	public void updateProduct(@RequestBody Product prod){
		service.updateProduct(prod);
	}
	
	@DeleteMapping("/product/{prodId}")
	   public void deleteProductsById(@PathVariable int prodId) {
			 service.deleteProductsById(prodId); 
	 }
}
