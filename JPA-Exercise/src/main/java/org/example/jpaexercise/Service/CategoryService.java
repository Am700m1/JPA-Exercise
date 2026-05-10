package org.example.jpaexercise.Service;

import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Model.Category;
import org.example.jpaexercise.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
//    ArrayList<Category> categories = new ArrayList<>();
    private final CategoryRepository categoryRepository;

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public List<Category> getCategories(){
        return categoryRepository.findAll();
    }

    public Boolean updateCategory(Integer id, Category category){
        Category oldCategory = categoryRepository.getById(id);

        if(oldCategory == null){
            return false;
        }

        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);

        return true;
    }

    public Boolean deleteCategory(Integer id){
        Category category = categoryRepository.getById(id);

        if(category == null){
            return false;
        }

        categoryRepository.delete(category);
        return true;
    }
}
