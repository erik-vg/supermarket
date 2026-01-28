package code.erik.supermarket.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import code.erik.supermarket.model.Product;
import code.erik.supermarket.service.ISupermarketService;
import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api/v1/product")
public class SupermarketController {

	private ISupermarketService supermarketService;

	public SupermarketController(ISupermarketService supermarketService) {
		this.supermarketService = supermarketService;
	}

	@PostMapping("/save")
	public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
		return new ResponseEntity<>(supermarketService.saveProduct(product), HttpStatus.CREATED);
	}
	
	@GetMapping("/retrieveProducts")
	public ResponseEntity<List<Product>> retrieveProducts () {
		return new ResponseEntity<>(supermarketService.retrieveProducts(), HttpStatus.OK);
	}
	
	@GetMapping("/findProduct/{id}")
	public ResponseEntity<Product> findProduct(@PathVariable Long id) {
		return new ResponseEntity<>(supermarketService.findProductById(id), HttpStatus.CREATED);
	}
	
	@PostMapping("/deleteProduct/{id}")
	public ResponseEntity<Product> deleteProduct(@PathVariable Long id) {
		supermarketService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}

}
