package co.istad.program.model;

import java.math.BigDecimal;

public class Product {
    Integer id;
    String name;
    String code;
    BigDecimal price;
    Integer quantity;
    boolean isDeleted;

    public Product() {}

    public Product( String name, String code, BigDecimal price, Integer quantity, boolean isDeleted) {
        this.name = name;
        this.code = code;
        this.price = price;
        this.quantity = quantity;
        this.isDeleted = isDeleted;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
