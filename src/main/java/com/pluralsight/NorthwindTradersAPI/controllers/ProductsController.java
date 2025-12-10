package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.interfaces.IProductDAO;
import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.ArrayList;

@RestController
public class ProductsController {
    private final IProductDAO productDAO;

    @Autowired
    public ProductsController(IProductDAO productDAO){
        this.productDAO = productDAO;
    }

    @RequestMapping(path = "/product", method = RequestMethod.GET)
    public List<Product> getProductList(){
       return productDAO.getAll();
    }

    @RequestMapping(path = "/product/{productId}", method = RequestMethod.GET)
    public Product getProductByID(@PathVariable int productId) {
        return productDAO.getById(productId);
    }
}
