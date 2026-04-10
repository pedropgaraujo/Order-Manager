package br.com.pedropgaraujo.purchasemanager.repository;

import br.com.pedropgaraujo.purchasemanager.model.Category;
import br.com.pedropgaraujo.purchasemanager.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {


}
