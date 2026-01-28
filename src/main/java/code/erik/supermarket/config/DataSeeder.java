package code.erik.supermarket.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import code.erik.supermarket.model.Product;
import code.erik.supermarket.repository.SupermarketRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DataSeeder implements CommandLineRunner {

	private final SupermarketRepository supermarketRepository;

	public DataSeeder(SupermarketRepository supermarketRepository) {
		this.supermarketRepository = supermarketRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		supermarketRepository.deleteAll();

		supermarketRepository.save(new Product(null, "Libro", 2450.00));
		supermarketRepository.save(new Product(null, "Silla", 2.00));
		supermarketRepository.save(new Product(null, "Bici", 20.00));
		supermarketRepository.save(new Product(null, "Celular", 50.00));

		log.info("Productos creados");

	}

}
