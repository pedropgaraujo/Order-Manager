package br.com.pedropgaraujo.purchasemanager;

import br.com.pedropgaraujo.purchasemanager.model.Category;
import br.com.pedropgaraujo.purchasemanager.model.ClientOrder;
import br.com.pedropgaraujo.purchasemanager.model.Product;
import br.com.pedropgaraujo.purchasemanager.model.Supplier;
import br.com.pedropgaraujo.purchasemanager.repository.CategoryRepository;
import br.com.pedropgaraujo.purchasemanager.repository.ClientOrderRepository;
import br.com.pedropgaraujo.purchasemanager.repository.ProductRepository;
import br.com.pedropgaraujo.purchasemanager.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ClientOrderRepository clientOrderRepository;
    @Autowired
    private SupplierRepository supplierRepository;

    public Principal(ProductRepository productRepository, CategoryRepository categoryRepository, ClientOrderRepository clientOrderRepository, SupplierRepository supplierRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.clientOrderRepository = clientOrderRepository;
        this.supplierRepository = supplierRepository;
    }

    Category categoryFurniture = new Category(null, "Furniture");
    Category categoryBooks = new Category(null, "Books");
    Category categoryEletronics = new Category(null, "Eletronics");

    Product notebook = new Product("Notebook", 5000.0, categoryEletronics);
    Product smartphone = new Product("Smartphone", 2500.0, categoryEletronics);
    Product javaBook = new Product("Livro Java", 150.0, categoryBooks);
    Product springBook = new Product("Livro Spring Boot", 100.0, categoryBooks);

    Supplier supplierTech = new Supplier("Tech Supplier");
    Supplier supplierBook = new Supplier("Global Library");

    ClientOrder clientOrder1 = new ClientOrder(1L, LocalDate.now());
    ClientOrder clientOrder2 = new ClientOrder(2L, LocalDate.now().minusDays(1));

    Scanner scan = new Scanner(System.in);

//    public void saveOnDBProduct() {
//        productRepository.save(notebook);
//    }
//
//    public void saveOnDBCategory() {
//        categoryRepository.save(categoryFurniture);
//    }
//
//    public void saveOnDbClientOrder() {
//        clientOrderRepository.save(clientOrder1);
//    }
//
//    public void principalOne() {
//        categoryEletronics.setProductList(List.of(notebook, smartphone));
//        categoryBooks.setProductList(List.of(javaBook, springBook));
//
//        categoryRepository.saveAll(List.of(categoryEletronics, categoryBooks));
//
//        System.out.println("Categoria e seus produtos:");
//        categoryRepository.findAll().forEach(c -> {
//            System.out.println(("Categoria: " + c.getName()));
//            c.getProductList().forEach(p ->
//                    System.out.println(" - Produto: " + p.getName()));
//        });
//    }

    public void principalTwo() {
        //Creating category on DB
        categoryRepository.saveAll(List.of(categoryEletronics, categoryBooks, categoryFurniture));

        //Creating suppliers on DB
        supplierRepository.saveAll(List.of(supplierTech, supplierBook));

        //Creating products on DB
        notebook.setSupplier(supplierTech);
        smartphone.setSupplier(supplierTech);
        javaBook.setSupplier(supplierBook);
        springBook.setSupplier(supplierBook);
        productRepository.saveAll(List.of(notebook, smartphone, javaBook, springBook));

        //Creating Orders
        ClientOrder clientOrder1 = new ClientOrder(null, LocalDate.now());
        ClientOrder clientOrder2 = new ClientOrder(null, LocalDate.now().minusDays(1));
        ClientOrder clientOrder3 = new ClientOrder(null, null);
        clientOrder1.setProductList(List.of(notebook, javaBook));
        clientOrder2.setProductList(List.of(smartphone, springBook));


        //Testing consults and verify relationship
        System.out.println("Products on category Eletronics: ");
        categoryRepository.findById(1L).ifPresent(c ->
                c.getProductList().forEach(p ->
                        System.out.println(" - " + p.getName())
                )
        );


        System.out.println("\nOrder and products: ");
        clientOrderRepository.findAll().forEach(o -> {
            System.out.println("Order " + o.getId() + ":");
            o.getProductList().forEach(p ->
                    System.out.println(" - " + p.getName()));
        });


        System.out.println("\nProducts and suppliers: ");
        productRepository.findAll()
                .forEach(p ->
                        System.out.println(
                                "Product: " + p.getName() +
                                        ", Supplier: " + p.getSupplier().getName()));
    }

    public void searchProductByName(){
        System.out.println("Wich product do you wanna search?");
        var productName = scan.nextLine();
        List<Product> productListByName = productRepository.findByNameContainingIgnoreCase(productName);
        System.out.println("Products founded on this search: ");
        productListByName.forEach(p -> {
            System.out.println(p.getName());
        });
    }

    public void searchProductByCategory(){
        System.out.println("Wich category do you like to search?");
        var productCategory = scan.nextLine();
        List<Product> productListByCategory = productRepository.findByCategoryName(productCategory);
        System.out.println("Products founded on this search: ");
        productListByCategory.forEach(p -> {
            System.out.println("Product: " + p.getName() + " | Category: "+ p.getCategory().getName());
        });
    }

    public void searchProductHigherThan(){
        System.out.println("Above what value would you like to search?");
        var productHiger = scan.nextDouble();
        List<Product> higherProductList = productRepository.findByPriceGreaterThan(productHiger);
        System.out.println("Products founded on this search: ");
        higherProductList.forEach(p  -> {
            System.out.println("Product: " + p.getName() + " | Price: "+ p.getPrice());
        });
    }

    public void searchProductLessThan(){
        System.out.println("Below what price range would you like to search?");
        var productLower = scan.nextDouble();
        List<Product> lowerProductList = productRepository.findByPriceLessThan(productLower);
        System.out.println("Products founded on this search: ");
        lowerProductList.forEach(p  -> {
            System.out.println("Product: " + p.getName() + " | Price: "+ p.getPrice());
        });
    }

    public void serachByContainsName(){
        System.out.println("Type the part the name of the product");
        var productPartName = scan.nextLine();
        List<Product> productsFoundedByName = productRepository.findByNameContainingIgnoreCase(productPartName);
        System.out.println("Products founded on this search: ");
        productsFoundedByName.forEach(p  -> {
            System.out.println("Product: " + p.getName());
        });
    }

    public void searchClientOrderDateNull(){
        ClientOrder clientOrder1 = new ClientOrder(null, LocalDate.now());
        ClientOrder clientOrder2 = new ClientOrder(null, LocalDate.now().minusDays(1));
        ClientOrder clientOrder3 = new ClientOrder(null, null);
        clientOrder1.setProductList(List.of(notebook, javaBook));
        clientOrder2.setProductList(List.of(smartphone, springBook));
        clientOrder3.setProductList(List.of(smartphone, springBook, javaBook));
        List<ClientOrder> clientOrderDateNull = clientOrderRepository.findByDateIsNull();
        System.out.println("This orders haven't date: ");
        clientOrderDateNull.stream().forEach(c -> {
            System.out.println("Product: " + c.getProductList());
        });

    }

}
