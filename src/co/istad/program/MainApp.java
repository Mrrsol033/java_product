package co.istad.program;

import co.istad.program.config.DbConfig;
import co.istad.program.model.Product;
import co.istad.program.service.ProductService;
import co.istad.program.service.ProductServiceImpl;
import co.istad.program.util.InputUtil;
import co.istad.program.util.ViewUtil;

import java.math.BigDecimal;
import java.util.List;

public class MainApp {
    public static void main() {

        DbConfig.getConnection();
        System.out.println(DbConfig.getInstance());
        ProductService  productService = new ProductServiceImpl();

        do {
            ViewUtil.printMenu();

            int option = InputUtil.getInteger("Enter menu option: ");

            switch (option) {
                case 1 -> {
                   try{
                       List<Product> productList = productService.findAll();
                       ViewUtil.printProductList(productList);
                   } catch (RuntimeException e) {
                       ViewUtil.printHeader(e.getMessage());
                   }
                }
                case 2 -> System.out.println("Search");
                case 3 -> {
                    String code = InputUtil.getText("Enter code: ");
                    String name = InputUtil.getText("Enter name: ");
                    BigDecimal price = new BigDecimal(InputUtil.getText("Enter price: "));
                    Integer quantity = InputUtil.getInteger("Enter quantity: ");
                    Product product = new Product(code, name, price, quantity, true);
                    productService.save(product);
                    try {
                        List<Product> productList = productService.findAll();
                        ViewUtil.printHeader("Products saved successfully");
                    } catch (RuntimeException e) {
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                case 4 -> {}
                case 5 -> {
                    String input = InputUtil.getText("Enter product ID: ");
                    try {
                        int id = Integer.parseInt(input); // convert String → int
                        productService.delete(id);        // pass int to Service
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                }
                case 0 -> System.exit(0);
                default -> {
                    System.out.println("Invalid option");
                }
            }
        } while (true);

    }
}
