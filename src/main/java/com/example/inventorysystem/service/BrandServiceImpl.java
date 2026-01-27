package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.exception.BrandNotFoundException;
import com.example.inventorysystem.model.Brand;
import com.example.inventorysystem.repository.BrandRepo;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepo brandRepo;

    public Brand saveBrand(Brand brand) {
        return brandRepo.save(brand);
    }

    public Brand getBrand(Long id) {
        return brandRepo.findById(id)
                .orElseThrow(() -> new BrandNotFoundException(id));
    }

   
    public List<Brand> listBrand() {
        return brandRepo.findAll();
    }


    public Brand updateBrand(Long id, Brand brand) {
        Brand existing = getBrand(id);

        if (brand.getBrandName() != null) {
            existing.setBrandName(brand.getBrandName());
        }

        return brandRepo.save(existing);
    }

    public void deleteBrand(Long id) {
        Brand brand = getBrand(id);
        brandRepo.delete(brand);
    }
}
