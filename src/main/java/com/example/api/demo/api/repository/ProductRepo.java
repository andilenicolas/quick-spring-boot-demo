package com.example.api.demo.api.repository;

import lombok.SneakyThrows;
import com.example.api.demo.api.domain.Product;
import com.example.api.demo.api.domain.Currency;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.math.BigInteger;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class ProductRepo {
    private final Collection<Product> productList = new ArrayList<>();


    public ProductRepo(){
        productList.addAll(getInitialProductList());
    }


    @SneakyThrows
    public Optional<Product> getById(Long id){
        if(id == null) throw new IllegalArgumentException(String.format("get product by id with illegal argument id={%s}", id));

        return productList.stream().filter(p -> Objects.equals(p.getId(), id)).findFirst();
    }

    public Collection<Product> getAll(){
        return productList;
    }

    @SneakyThrows
    public Product add(Product product){
        if(product == null) throw new IllegalArgumentException(String.format("add product with illegal argument product={%s}", product));

        Product toAdd = product.toBuilder().id(getRandomProductId()).build();
        productList.add(toAdd);
        return toAdd;
    }

    @SneakyThrows
    public Product update(Product product){
        if(product == null) throw new IllegalArgumentException(String.format("add product with illegal argument product={%s}", product));

        Optional<Product> toUpdate = getById(product.getId());
        if(toUpdate.isEmpty()){
            throw new Exception(String.format("We could not find the product to update, argument product={%s}", product));
        }

        productList.remove(toUpdate.get());

        Product updated = toUpdate.get().toBuilder()
                .name(product.getName())
                .currency(product.getCurrency())
                .quantity(product.getQuantity())
                .price(product.getPrice())
                .build();

        productList.add(updated);

        return updated;
    }

    @SneakyThrows
    public Product deleteById(Long id){
        if(id == null) throw new IllegalArgumentException(String.format("get product by id with illegal argument id={%s}", id));

        Optional<Product> toDelete = productList.stream().filter(p -> Objects.equals(p.getId(), id)).findFirst();
        if(toDelete.isEmpty()){
            throw new Exception(String.format("We could not find the product to delete, argument id={%s}", id));
        }

        productList.remove(toDelete.get());
        return toDelete.get();
    }

    // Helpers

    private Collection<Product> getInitialProductList(){
        Collection<Product> list = new ArrayList<>();
        for(int i=0; i<5; i++){
            list.add(createFakeProduct((long) i));
        }
        return list;
    }

    private static Product createFakeProduct() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        Long productId = random.nextLong(1, 1000);
        return createFakeProduct(productId);
    }

    private static Long getRandomProductId(){
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return random.nextLong(1, 1000);
    }

    private static Product createFakeProduct(Long productId) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return Product.builder()
                .id(productId)
                .name("Product-" + random.nextInt(1, 100))
                .price(roundTo2DecimalPlaces(BigDecimal.valueOf(random.nextDouble(10.0, 5000.0))))
                .currency(Currency.values()[random.nextInt(0, 2)])
                .quantity(BigInteger.valueOf(random.nextInt(1, 1000)))
                .build();
    }

    private static BigDecimal roundTo2DecimalPlaces(BigDecimal price){
        if(price == null){
            price = BigDecimal.ZERO;
        }

        return price.setScale(2, RoundingMode.HALF_UP);
    }
}
