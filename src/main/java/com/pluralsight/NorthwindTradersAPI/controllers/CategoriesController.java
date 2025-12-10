package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTradersAPI.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoriesController {
   private final ICategoryDAO categoryDAO;

    @Autowired
    public CategoriesController(ICategoryDAO categoryDAO){
        this.categoryDAO = categoryDAO;
    }

    @RequestMapping(path = "/category", method = RequestMethod.GET)
    public List<Category> getCategoryList(){
       return categoryDAO.getAll();
    }

    @RequestMapping(path = "/category/{categoryId}", method = RequestMethod.GET)
    public Category getCategoryByID(@PathVariable int categoryId){
        return categoryDAO.getById(categoryId);
    }
}
