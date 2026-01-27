package com.example.inventorysystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.inventorysystem.model.Brand;
import com.example.inventorysystem.service.BrandService;

@RestController
@RequestMapping("/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping
    public Brand createBrand(@RequestBody Brand brand) {
        return brandService.saveBrand(brand);
    }

    @GetMapping("/{id}")
    public Brand getBrand(@PathVariable Long id) {
        return brandService.getBrand(id);
    }

    @GetMapping
    public List<Brand> getAllBrands() {
        return brandService.listBrand();
    }

    @PutMapping("/{id}")
    public Brand updateBrand(@PathVariable Long id,
                             @RequestBody Brand brand) {
        return brandService.updateBrand(id, brand);
    }

    @DeleteMapping("/{id}")
    public void deleteBrand(@PathVariable Long id) {
        brandService.deleteBrand(id);
    }
}
