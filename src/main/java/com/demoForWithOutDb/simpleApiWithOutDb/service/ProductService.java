package com.demoForWithOutDb.simpleApiWithOutDb.service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.demoForWithOutDb.simpleApiWithOutDb.model.Product;

@Service
public class ProductService {
	
	List<Product> products = new ArrayList<>(Arrays.asList(
		    new Product(12, "suresh", 45),
		    new Product(13, "ramesh", 45),
		    new Product(14, "giesh", 45)
		));
	
	public List<Product> getProduct(){
		return products;
	}

	public Product getProductsById(int prodId) {
		return products.stream().filter(p -> p.getProdId() == prodId).findFirst().get();
		
//		.findFirst().orElse(new Product( prodId:100, prodName:"no item", price:0));
	}
	
	public void addProduct(Product prod){
		products.add(prod);
	}

	public void updateProduct(Product prod) {
		int index = 0;
		for(int i=0;i<products.size();i++) 
		 if(products.get(i).getProdId() == prod.getProdId()) 
				index = i;
		products.set(index,prod);
	}

	public void deleteProductsById(int prodId) {
		int index = 0;
		for(int i=0;i<products.size();i++) 
		 if(products.get(i).getProdId() == prodId) 
				index = i;
		products.remove(index);	
	}
	
}
