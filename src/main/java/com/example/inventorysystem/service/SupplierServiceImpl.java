package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.exception.SupplierNotFoundException;
import com.example.inventorysystem.model.Supplier;
import com.example.inventorysystem.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepo supplierRepo;

    public Supplier saveSupplier(Supplier supplier) {
        return supplierRepo.save(supplier);
    }

    public Supplier getSupplier(Long id) {
        return supplierRepo.findById(id)
                .orElseThrow(() -> new SupplierNotFoundException(id));
    }

    public List<Supplier> listSupplier() {
        return supplierRepo.findAll();
    }

    public Supplier updateSupplier(Long id, Supplier supplier) {

        Supplier existing = getSupplier(id);

        if (supplier.getName() != null) {
            existing.setName(supplier.getName());
        }
        if (supplier.getPhone() != null) {
            existing.setPhone(supplier.getPhone());
        }
        if (supplier.getEmail() != null) {
            existing.setEmail(supplier.getEmail());
        }
        if (supplier.getAddress() != null) {
            existing.setAddress(supplier.getAddress());
        }

        return supplierRepo.save(existing);
    }

    public void deleteSupplier(Long id) {
        Supplier supplier = getSupplier(id);
        supplierRepo.delete(supplier);
    }
}
