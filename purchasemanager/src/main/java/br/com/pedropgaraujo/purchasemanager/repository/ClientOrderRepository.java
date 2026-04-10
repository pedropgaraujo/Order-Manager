package br.com.pedropgaraujo.purchasemanager.repository;

import br.com.pedropgaraujo.purchasemanager.model.ClientOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientOrderRepository extends JpaRepository<ClientOrder, Long> {

    List<ClientOrder> findByDateIsNull();
}
