package com.eatery.Cafe.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Supplier;
// import com.eatery.Cafe.Repositories.SupplierMailRepo;
// import com.eatery.Cafe.Repositories.SupplierPhoneRepo;
import com.eatery.Cafe.Repositories.SupplierRepo;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepo supplierRepo;

    public List<Supplier> getAllSuppliers() {
        return supplierRepo.findAll();  // Returns all suppliers from the database
    }

    public Optional<Supplier> getSupplierById(Long supplierId) {
        return supplierRepo.findById(supplierId);  // Fetches supplier by ID
    }

    public void saveSupplier(Supplier supplier) {
        supplierRepo.save(supplier);  // Saves or updates the supplier in the database
    }

    public void deleteSupplier(Long supplierId) {
        if (supplierRepo.existsById(supplierId)) {
            supplierRepo.deleteById(supplierId);  // Deletes supplier by ID
        } else {
            throw new RuntimeException("Supplier with ID " + supplierId + " not found.");
        }
    }
}
