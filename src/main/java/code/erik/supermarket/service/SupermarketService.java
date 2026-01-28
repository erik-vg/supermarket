package code.erik.supermarket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import code.erik.supermarket.exception.ResourceNotFoundException;
import code.erik.supermarket.model.Product;
import code.erik.supermarket.repository.SupermarketRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SupermarketService implements ISupermarketService {

	private SupermarketRepository supermarketRepository;

	public SupermarketService(SupermarketRepository supermarketRepository) {
		this.supermarketRepository = supermarketRepository;
	}

	@Override
	public Product saveProduct(Product product) {
		return supermarketRepository.save(product);
	}

	@Override
	public List<Product> retrieveProducts() {
		return supermarketRepository.findAll();
	}

	@Override
	public Product findProductById(Long id) {
		return find(id);
	}

	@Override
	public void deleteProduct(Long id) {
		Product prod = find(id);
		supermarketRepository.delete(prod);
	}

	private Product find(Long id) {
		return supermarketRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con el id: " + id));
	}

}
