package co.istad.program.service;

import co.istad.program.deo.ProductDeo;
import co.istad.program.deo.ProductDeoImpl;
import co.istad.program.model.Product;
import co.istad.program.util.ViewUtil;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductDeo  productDeo;

    public ProductServiceImpl() {
        productDeo = new ProductDeoImpl();
    }


    @Override
    public void save(Product product) {
        try {
            int effectedRows = productDeo.save(product);
            if (effectedRows < 1) {
                throw new SQLException("Product save failed");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> findAll() {
        try {
            return productDeo.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        try {
            boolean delete = productDeo.delete(id);
            if (delete) {
                System.out.println("Product deleted successfully");
            } else {
                System.out.println("Product not found");
            }
        } catch (SQLException e) {
            ViewUtil.print("Database error while deleting product", true);
            throw new RuntimeException(e);
        }

    }

}


