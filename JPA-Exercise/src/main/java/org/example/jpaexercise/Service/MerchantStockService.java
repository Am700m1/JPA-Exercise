package org.example.jpaexercise.Service;

import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Model.Merchant;
import org.example.jpaexercise.Model.MerchantStock;
import org.example.jpaexercise.Model.Product;
import org.example.jpaexercise.Repository.MerchantRepository;
import org.example.jpaexercise.Repository.MerchantStockRepository;
import org.example.jpaexercise.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductRepository productRepository;
    private final MerchantRepository merchantRepository;
    private final MerchantStockRepository merchantStockRepository;


    public List<MerchantStock> getMerchantStocks(){
        return merchantStockRepository.findAll();
    }

    public Integer addMerchantStock(MerchantStock merchantStock){

        Merchant merchant = merchantRepository.getById(merchantStock.getMerchantId());
        Product product = productRepository.getById(merchantStock.getProductId());
        if(merchant == null){
            return 2;
        }
        if(product == null) {
            return 3;
        }

        merchantStockRepository.save(merchantStock);
        return 1;

    }

    public Integer updateMerchantStock(Integer id, MerchantStock merchantStock){
        Merchant merchant = merchantRepository.getById(merchantStock.getMerchantId());
        Product product = productRepository.getById(merchantStock.getProductId());
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);

        if(merchant == null){
            return 2;
        }else if(product == null) {
            return 3;
        }else if(oldMerchantStock == null){
            return 4;
        }

        oldMerchantStock.setProductId(merchantStock.getProductId());
        oldMerchantStock.setMerchantId(merchantStock.getMerchantId());
        oldMerchantStock.setStock(merchantStock.getStock());
        merchantStockRepository.save(oldMerchantStock);

        return 1;
    }

    public Boolean deleteMerchantStocks(Integer id){
        MerchantStock merchantStock = merchantStockRepository.getById(id);

        if(merchantStock == null){
            return false;
        }
        merchantStockRepository.delete(merchantStock);
        return true;
    }

    public Integer addMerchantStocks(Integer productID, Integer merchantID, Integer stock){
        Product product = productRepository.getById(productID);
        Merchant merchant = merchantRepository.getById(merchantID);

        if(merchant == null){
            return 2;
        }

        if(product == null){
            return 3;
        }

        MerchantStock merchantStock = merchantStockRepository.getMerchantStockByMerchantIdAndProductId(productID,merchantID);

        if(merchantStock ==null){
            return 0;
        }

        merchantStock.setStock(merchantStock.getStock() + stock);
        return 1;


    }
}
