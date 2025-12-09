package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.model.Category;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoriesController {
    private List<Category> categoryList;

    public CategoriesController(){
        categoryList = new ArrayList<>();
        categoryList.add(new Category(1, "Dried Goods"));
        categoryList.add(new Category(2, "Vegetables"));
        categoryList.add(new Category(3, "Fruits"));
    }

    @RequestMapping(path = "/category", method = RequestMethod.GET)
    public List<Category> getCategoryList(){
        return categoryList;
    }

    @RequestMapping(path = "/category/{categoryId}", method = RequestMethod.GET)
    public Category getCategoryByID(@PathVariable int categoryId){
        for(Category c : categoryList){
            if(categoryId == c.getCategoryId()){
                return c;
            }
        }
        return null;
    }
}
