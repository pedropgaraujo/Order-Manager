package br.com.pedropgaraujo.purchasemanager.repository;

import br.com.pedropgaraujo.purchasemanager.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String productName);

    List<Product> findByCategoryName(String productCategory);

    List<Product> findByPriceGreaterThan(Double productPrice);

    List<Product> findByPriceLessThan(Double productPrice);
}
