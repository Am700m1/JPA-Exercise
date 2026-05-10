package org.example.jpaexercise.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jpaexercise.Api.ApiResponse;
import org.example.jpaexercise.Model.Merchant;
import org.example.jpaexercise.Service.MerchantService;
import org.example.jpaexercise.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    @GetMapping("/get-merchants")
    public ResponseEntity<?> getMerchants(){
        List<Merchant> merchants = merchantService.getMerchants();
        if(merchants.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no merchants added yet!"));
        }else{
            return ResponseEntity.status(200).body(merchants);
        }
    }


    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant was added successfully"));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable Integer id, @RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if(merchantService.updateMerchant(id, merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant was updated successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant was not found!"));
        }
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id){
        if(merchantService.deleteMerchant(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant was deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant was not found!"));
        }
    }

    @PutMapping("/add-merchant-stocks/{productId}/{merchantId}/{stock}")
    public ResponseEntity<?> addMerchantStocks(@PathVariable Integer productId, @PathVariable Integer merchantId, @PathVariable Integer stock){
        return switch (merchantStockService.addMerchantStocks(productId, merchantId, stock)){
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Merchant Stocks were added successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Merchant ID does not exist!"));
            case 3 -> ResponseEntity.status(400).body(new ApiResponse("Product ID does not exist!"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Merchant Stock does not exist!"));
        };
    }

}
