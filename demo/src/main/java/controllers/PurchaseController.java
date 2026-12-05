package controllers;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import repositories.PurchaseRepository;
import model.Purchase;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
    // constructor injection of PurchaseRepository as final
    private final PurchaseRepository purchaseRepository;

    public PurchaseController(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }
    @PostMapping
    public void storePurchase(@RequestBody Purchase purchase){
        purchaseRepository.storePurchase(purchase);
    }
    @GetMapping
    public List<Purchase> findPurchases() {
        return purchaseRepository.findAllPurchases();
    }
}