package hello.productservice.domain.product;

import lombok.Data;

@Data
public class Product {

    private Long id;
    private String productName;
    private Integer price;
    private Integer quantity;

    public Product() {
    }

}



