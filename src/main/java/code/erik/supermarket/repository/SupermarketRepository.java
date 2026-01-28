package code.erik.supermarket.repository;

import org.springframework.stereotype.Repository;

import code.erik.supermarket.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface SupermarketRepository extends JpaRepository<Product, Long> {

}
