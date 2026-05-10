package org.example.jpaexercise.Repository;

import org.example.jpaexercise.Model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Integer> {
}
