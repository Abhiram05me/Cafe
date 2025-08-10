package com.eatery.Cafe.Services;

import com.eatery.Cafe.Models.Purchases;
import com.eatery.Cafe.Repositories.PurchasesRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchasesService {

    @Autowired
    private PurchasesRepo purchasesRepo;

    public List<Purchases> getAllPurchases() {
        return purchasesRepo.getAllPurchases();
    }

    public void savePurchase(Purchases purchase) {
        purchasesRepo.addQuantity(purchase.getPurchasedInventoryId(),purchase.getQuantity());   
        purchasesRepo.savePurchase(purchase);
    }
}
    