package co.istad.program.service;

import co.istad.program.model.Product;

import java.util.List;

public interface ProductService {

    void save(Product product);

    List<Product> findAll();

    void delete(int id);
}
