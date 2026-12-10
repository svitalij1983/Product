package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShopRepositoryTest {

    @Test
    public void testRemoveWhenProductExist(){
        ShopRepository repository = new ShopRepository();
        Product product1 = new Product(20,"Игрушка", 5_000);
        Product product2 = new Product(21, "Планшет", 40_000);
        Product product3 = new Product(22, "Ботинки", 18_000);

        repository.add(product1);
        repository.add(product2);
        repository.add(product3);
        repository.remove(21);

        Product[] actual = repository.findAll();
        Product[] expected = { product1, product3 };

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testRemoveWhenProductNotExist(){
        ShopRepository repository = new ShopRepository();
        Product product1 = new Product(20,"Игрушка", 5_000);
        Product product2 = new Product(21, "Планшет", 40_000);
        Product product3 = new Product(22, "Ботинки", 18_000);

        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Assertions.assertThrows(NotFoundException.class,
                ()-> repository.remove(75));


    }

}