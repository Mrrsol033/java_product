package co.istad.program.deo;

import co.istad.program.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDeo {

    List<Product> findAll() throws SQLException;

    int save(Product product) throws SQLException;

    boolean delete(int id) throws SQLException;


}
