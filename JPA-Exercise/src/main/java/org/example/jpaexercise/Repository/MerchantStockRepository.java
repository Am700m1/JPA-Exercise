package org.example.jpaexercise.Repository;

import org.example.jpaexercise.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MerchantStockRepository extends JpaRepository<MerchantStock, Integer> {

    MerchantStock getMerchantStockByMerchantIdAndProductId(Integer merchantId, Integer productId);
}
