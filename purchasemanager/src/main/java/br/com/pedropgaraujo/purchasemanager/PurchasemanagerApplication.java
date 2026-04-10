package br.com.pedropgaraujo.purchasemanager;

import br.com.pedropgaraujo.purchasemanager.model.ClientOrder;
import br.com.pedropgaraujo.purchasemanager.repository.CategoryRepository;
import br.com.pedropgaraujo.purchasemanager.repository.ClientOrderRepository;
import br.com.pedropgaraujo.purchasemanager.repository.ProductRepository;
import br.com.pedropgaraujo.purchasemanager.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ExecutionException;

@SpringBootApplication
public class PurchasemanagerApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ClientOrderRepository clientOrderRepository;
    @Autowired
    private SupplierRepository supplierRepository;

	public static void main(String[] args) {
		SpringApplication.run(PurchasemanagerApplication.class, args);
	}

    @Override
    public void run(String... args) throws ExecutionException{
        Principal principal = new Principal(productRepository,categoryRepository,clientOrderRepository, supplierRepository);
//        principal.saveOnDBProduct();
//        principal.saveOnDBCategory();
//        principal.saveOnDbClientOrder();
//        principal.principalOne();
//        principal.principalTwo();
//        principal.searchProductByName();
//        principal.searchProductByCategory();
//        principal.searchProductHigherThan();
//        principal.searchProductLessThan();
        principal.serachByContainsName();
//        principal.searchClientOrderDateNull();


    }

}
