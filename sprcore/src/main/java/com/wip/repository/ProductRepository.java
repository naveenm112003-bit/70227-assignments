package com.wip.repository;
import org.springframework.stereotype.Repository;
import com.wip.model.Product;

@Repository
public class ProductRepository {
	public Product getProduct() {
		Product p = new Product();
		p.setPid(01);
		p.setPname("Tv");
		return p;		
	}	
}
