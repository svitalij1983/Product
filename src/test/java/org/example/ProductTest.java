package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test
    public void TestAddTitle(){

        Product product = new Product(10, "Бутылка воды", 35);
        String expected = product.title;
        String actual = product.getTitle();


        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void TestAddId(){

        Product product = new Product(10, "Бутылка воды", 35);
        int expected = product.id;
        int actual = product.getId();


        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void TestAddPrice(){

        Product product = new Product(10, "Бутылка воды", 35);
        int expected = product.price;
        int actual = product.getPrice();


        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void TestSetTitle(){
        Product product = new Product(10, "Бутылка воды", 35);
        product.setTitle("Бутылка воды");
        String actual = product.getTitle();

        Assertions.assertEquals("Бутылка воды", actual);
    }

    @Test
    public void TestSetPrice(){
        Product product = new Product(10, "Бутылка воды", 35);
        product.setPrice(35);
        int actual = product.getPrice();

        Assertions.assertEquals(35, actual);
    }

}