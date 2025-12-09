package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.ArrayList;

@RestController
public class ProductsController {
    private List<Product> productList;

    public ProductsController(){
        productList = new ArrayList<>();
        productList.add(new Product(1, "Chips", 1, 2.50));
        productList.add(new Product(2, "Apple", 2, 1.50));
        productList.add(new Product(3, "Celery", 3, 4.50));
    }

    @RequestMapping(path = "/product", method = RequestMethod.GET)
    public List<Product> getProductList(){
        return productList;
    }

    @RequestMapping(path = "/product/{productId}", method = RequestMethod.GET)
    public Product getProductByID(@PathVariable int productId){
        for(Product p : productList){
            if(p.getProductId() == productId){
                return p;
            }
        }
        return null;
    }

    @RequestMapping(path = "/product?name={productName}", method = RequestMethod.GET)
    public Product getProductByName(@PathVariable String productName){
        for(Product p : productList){
            if(productName.equalsIgnoreCase(p.getProductName())){
                return p;
            }
        }
        return null;
    }
    @RequestMapping(path = "/product?categoryId={categoryId}", method = RequestMethod.GET)
    public Product getProductByCategoryID(@PathVariable int categoryId){
        for(Product p : productList){
            if(categoryId == p.getCategoryId()){
                return p;
            }
        }
        return null;
    }
    @RequestMapping(path = "/product?price={unitPrice}", method = RequestMethod.GET)
    public Product getProductByCategoryID(@PathVariable double unitPrice){
        for(Product p : productList){
            if(unitPrice == p.getUnitPrice()){
                return p;
            }
        }
        return null;
    }
}
