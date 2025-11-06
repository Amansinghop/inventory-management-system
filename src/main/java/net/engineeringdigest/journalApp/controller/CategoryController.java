package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Category;
import net.engineeringdigest.journalApp.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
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
    @PutMapping("id/{id}")
    public Category update(@PathVariable Long id,@RequestBody Category newentry){
        Category oldentry = categoryService.find(id).orElse(null);
        if(oldentry!= null){
            oldentry.setName(newentry.getName()!=null&&!newentry.getName().equals("")? newentry.getName() : oldentry.getName());
            oldentry.setDescription(newentry.getDescription()!=null&&!newentry.getDescription().equals("")? newentry.getDescription() : oldentry.getDescription());
        }
        categoryService.saveAll(oldentry);
        return oldentry;
    }
    @DeleteMapping("id/{id}")
    public Boolean delete(@PathVariable Long id){
        categoryService.deleteById(id);
        return true;
    }


}
