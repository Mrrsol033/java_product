package co.istad.program.deo;

import co.istad.program.config.DbConfig;
import co.istad.program.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDeoImpl implements ProductDeo {

    // Dependency
    private final Connection conn;

    public ProductDeoImpl() {
        conn = DbConfig.getInstance();
    }

    @Override
    public List<Product> findAll() throws SQLException {

        // Step 4: Create statement object
        Statement stmt = conn.createStatement();

        // Step 5: Execute SQL or Query
        final String SQL = """
                SELECT *
                FROM product
                """;
        ResultSet rs = stmt.executeQuery(SQL);

        // Step 6: Process ResultSet
        List<Product> productList = new ArrayList<>();
        while(rs.next()) {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQuantity(rs.getInt("qty"));
            product.setDeleted(rs.getBoolean("is_deleted"));
            productList.add(product);
        }

        return productList;
    }

    @Override
    public int save(Product product) throws SQLException {

        final String SQL = """
                INSERT INTO product (code, name, price, qty, is_deleted)
                VALUES (?, ?, ?, ?, ?)
                """;

        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, product.getCode());
        pstmt.setString(2, product.getName());
        pstmt.setBigDecimal(3, product.getPrice());
        pstmt.setInt(4, product.getQuantity());
        pstmt.setBoolean(5, product.isDeleted());
        return pstmt.executeUpdate();

    }

    @Override
    public boolean delete(int id) throws SQLException {
        final String SQL = "DELETE FROM product WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setInt(1, id); // use setInt for integer id
            return pstmt.executeUpdate() > 0;
        }
    }
}
