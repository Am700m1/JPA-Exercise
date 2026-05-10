package org.example.jpaexercise.Service;

import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Model.Merchant;
import org.example.jpaexercise.Model.MerchantStock;
import org.example.jpaexercise.Model.Product;
import org.example.jpaexercise.Model.User;
import org.example.jpaexercise.Repository.MerchantRepository;
import org.example.jpaexercise.Repository.MerchantStockRepository;
import org.example.jpaexercise.Repository.ProductRepository;
import org.example.jpaexercise.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final ProductRepository productRepository;
    private final MerchantRepository merchantRepository;
    private final MerchantStockRepository merchantStockRepository;
    private final UserRepository userRepository;
    private final ProductService productService;


    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        user.setWishlist(new ArrayList<>());
        userRepository.save(user);
    }

    public Boolean updateUser(Integer id, User user){
        User oldUser = userRepository.getById(id);

        if(oldUser == null){
            return false;
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        oldUser.setWishlist(user.getWishlist());

        userRepository.save(oldUser);
        return true;
    }

    public Boolean deleteUser(Integer id){
        User user = userRepository.getById(id);

        if(user == null) {
            return false;
        }

        userRepository.delete(user);
        return true;
    }


    public Integer buyProduct(Integer userId, Integer productId, Integer merchantId){

        User user = userRepository.getById(userId);
        Product product = productRepository.getById(productId);
        Merchant merchant = merchantRepository.getById(merchantId);
        MerchantStock merchantStock = merchantStockRepository.getMerchantStockByMerchantIdAndProductId(merchantId, productId);

        if (user == null) return 2;
        if (product == null) return 3;
        if (merchant == null) return 4;
        if (merchantStock == null) return 0;
        if (merchantStock.getStock() <= 0) return 6;
        if (user.getBalance() < product.getPrice()) return 5;

        user.setBalance(user.getBalance() - product.getPrice());
        merchantStock.setStock(merchantStock.getStock() - 1);
        productService.addToPurchasedList(productId);
        return 1;
    }

    public Integer addProduct(Integer userId, Product product){
        User user = userRepository.getById(userId);

        if(user == null){
            return 0;
        }else if(!user.getRole().equalsIgnoreCase("admin")){
            return 2;
        }

        productRepository.save(product);
        return 1;
    }

    public Integer addOffer(Integer userId, Integer productId, Integer percentage){
        User user = userRepository.getById(userId);
        Product product = productRepository.getById(productId);

        if(user == null) return 0;
        if(product == null) return 3;
        if(percentage >= 100 || percentage <= 0) return 4;
        if(!user.getRole().equalsIgnoreCase("admin")){
            return 2;
        }

        product.setIsOffer(true);
        product.setPrice(product.getPrice() * (1 - percentage/100.0));
        productRepository.save(product);
        return 1;
    }

    public ArrayList<Product> getDiscountedProducts(){
        List<Product> products = productRepository.findAll();
        ArrayList<Product> discountedProducts = new ArrayList<>();

        for(Product product: products){
            if(product.getIsOffer()){
                discountedProducts.add(product);
            }
        }

        return discountedProducts;
    }

    public ArrayList<Product> getWishlist(Integer userId){
        User user = userRepository.getById(userId);
        if(user == null) return null;

        List<Product> products = productRepository.findAll();
        ArrayList<Integer> integerWishlist = user.getWishlist();
        ArrayList<Product> wishlist = new ArrayList<>();

        for(Integer item: integerWishlist) {
            for (Product product : products) {
                if (product.getId().equals(item)){
                    wishlist.add(product);
                }
            }
        }
        return wishlist;
    }

    public Integer addToWishList(Integer userId, Integer productId){
        List<Product> products = productRepository.findAll();

        User user = userRepository.getById(userId);
        if(user == null) return 3;

        ArrayList<Integer> wishList = user.getWishlist();


        for(Integer product: wishList){
            if(product.equals(productId)){
                return 0;
            }
        }

        for(Product product: products){
            if(product.getId().equals(productId)){
                wishList.add(product.getId());
                user.setWishlist(wishList);
                userRepository.save(user);
                return 1;
            }
        }
        return 2;
    }

}
