package com.example.inventorysystem.service;

import java.util.List;
import com.example.inventorysystem.model.Supplier;

public interface SupplierService {

    Supplier saveSupplier(Supplier supplier);

    Supplier getSupplier(Long id);

    List<Supplier> listSupplier();

    Supplier updateSupplier(Long id, Supplier supplier);

    void deleteSupplier(Long id);
}
