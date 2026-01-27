package com.example.inventorysystem.service;

import java.util.List;
import com.example.inventorysystem.model.Brand;

public interface BrandService {

    Brand saveBrand(Brand brand);

    Brand getBrand(Long id);

    List<Brand> listBrand();

    Brand updateBrand(Long id, Brand brand);

    void deleteBrand(Long id);
}
