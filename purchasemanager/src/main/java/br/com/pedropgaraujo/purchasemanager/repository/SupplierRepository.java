package br.com.pedropgaraujo.purchasemanager.repository;

import br.com.pedropgaraujo.purchasemanager.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository <Supplier, Long> {
}
