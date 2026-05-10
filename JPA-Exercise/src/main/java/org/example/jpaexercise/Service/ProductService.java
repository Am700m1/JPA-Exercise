package org.example.jpaexercise.Service;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Model.Category;
import org.example.jpaexercise.Model.Product;
import org.example.jpaexercise.Repository.CategoryRepository;
import org.example.jpaexercise.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor


public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Getter
    ArrayList<Product> purchasedProducts = new ArrayList<>();



    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Boolean addProduct(@RequestBody @Valid Product product){
        Category category = categoryRepository.getById(product.getCategoryID());

        if(category == null){
            return false;
        }
        product.setIsOffer(false);
        productRepository.save(product);
        return true;
    }

    public Integer updateProduct(Integer id, Product product){
        Category category = categoryRepository.getById(product.getCategoryID());
        Product oldProduct = productRepository.getById(id);

        if(category == null){
            return 2;
        }
        if(oldProduct == null){
            return 0;
        }

        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryID(product.getCategoryID());
        oldProduct.setIsOffer(product.getIsOffer());

        productRepository.save(oldProduct);

        return 1;

    }

    public Boolean deleteProduct(Integer id){
        Product product = productRepository.getById(id);

        if(product == null){
            return false;
        }

        productRepository.delete(product);
        return false;
    }

    public List<Product> getProductsByCategory(Integer categoryId){

        return productRepository.getProductsByCategoryID(categoryId);
    }

    public List<Product> sortBasedOnPrice(){
        List<Product> sortedBasedOnPrice = productRepository.findAll();
        sortedBasedOnPrice.sort(new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                if (o1.getPrice() == o2.getPrice()) {
                    return 0;
                }
                return o1.getPrice() < o2.getPrice() ? -1 : 1;
            }
        });

        return sortedBasedOnPrice;
    }


    public List<Product> sortBasedOnName(){
        List<Product> sortedBasedOnName = productRepository.findAll();
        sortedBasedOnName.sort(new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        return sortedBasedOnName;
    }

    public void addToPurchasedList(Integer productId){
        Product product = productRepository.getById(productId);
        if(product != null){
            purchasedProducts.add(product);
        }
    }

}
