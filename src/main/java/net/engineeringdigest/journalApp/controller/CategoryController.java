package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Category;
import net.engineeringdigest.journalApp.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorys")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping
    public List<Category> getall(){
        return categoryService.findAll();
    }
    @PostMapping
    public Boolean save(@RequestBody Category category){
        categoryService.saveAll(category);
        return true;
    }
    @GetMapping("id/{id}")
    public Category find(@PathVariable Long id){
        return categoryService.find(id).orElse(null);
    }
    @DeleteMapping("id/{id}")
    public Boolean delete(@PathVariable Long id){
        categoryService.deleteById(id);
        return true;
    }


}
