package org.example.jpaexercise.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Api.ApiResponse;
import org.example.jpaexercise.Model.Product;
import org.example.jpaexercise.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get-products")
    public ResponseEntity<?> getProducts(){
        List<Product> products = productService.getProducts();

        if(products.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no products added yet!"));
        }else{
            return ResponseEntity.status(200).body(products);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if(productService.addProduct(product)){
            return ResponseEntity.status(200).body(new ApiResponse("Product was added successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Category ID does not exist!"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        return switch (productService.updateProduct(id, product)){
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Product was updated successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Category ID does not exist!"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Product was not found!"));
        };
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){
        if(productService.deleteProduct(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Product was deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Product was not found!"));
        }
    }


    @GetMapping("/get-by-category/{categoryId}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable Integer categoryId){
        List<Product> products = productService.getProductsByCategory(categoryId);
        if(products.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no products in that category!"));
        }else{
            return ResponseEntity.status(200).body(products);
        }
    }

    @GetMapping("/get-products/price-sorted")
    public ResponseEntity<?> sortBasedOnPrice(){
        List<Product> sortedProducts = productService.sortBasedOnPrice();

        if(sortedProducts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no products added yet!"));
        }else{
            return ResponseEntity.status(200).body(sortedProducts);
        }
    }

    @GetMapping("/get-products/name-sorted")
    public ResponseEntity<?> sortBasedOnName(){
        List<Product> sortedProducts = productService.sortBasedOnName();

        if(sortedProducts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no products added yet!"));
        }else{
            return ResponseEntity.status(200).body(sortedProducts);
        }
    }


    @GetMapping("/purchase-history")
    public ResponseEntity<?> getPurchaseHistory(){
        ArrayList<Product> purchaseHistory = productService.getPurchasedProducts();

        if(purchaseHistory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no products inside the purchaseHistory!"));
        }else{
            return ResponseEntity.status(200).body(purchaseHistory);
        }
    }
}
