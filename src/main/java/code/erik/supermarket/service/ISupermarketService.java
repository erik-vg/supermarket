package code.erik.supermarket.service;

import java.util.List;

import code.erik.supermarket.model.Product;

public interface ISupermarketService {

	Product saveProduct(Product product);
	
	List<Product> retrieveProducts();
	
	Product findProductById(Long id);
	
	void deleteProduct(Long id);

}
