package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.Category;
import net.engineeringdigest.journalApp.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
@Component
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;
    public void saveAll(Category category){
        categoryRepository.save(category);
    }
    public List<Category> findAll(){
        return categoryRepository.findAll();
    }
    public Optional<Category> find(Long id){
        return categoryRepository.findById(id);
    }
    public void deleteById(Long id){
        categoryRepository.deleteById(id);

    }



}
