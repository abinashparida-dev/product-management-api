package com.project.productapi.service;

import com.project.productapi.entity.Product;
import com.project.productapi.exception.NoProductsFound;
import com.project.productapi.exception.ProductAlreadyExist;
import com.project.productapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService{
    @Autowired
    ProductRepository prodRepo;

    public Product addProduct(Product product){
        if (prodRepo.existsByName(product.getName())){
            throw new ProductAlreadyExist("The product " + product.getName() +" is already exist");
        }
        return prodRepo.save(product);
    }

    public List<Product> getAllProducts(){
        List<Product> prods = prodRepo.findAll();
        if (prods.isEmpty()){
            throw new NoProductsFound("There is No available..!");
        }
        return prods;
    }

    public Product getTheProduct(Long id){
        return prodRepo.findById(id).orElseThrow(()-> new NoProductsFound("No product available"));
    }

    public Product updateProduct(Long id, Product updated){
        Product oldProductToBeUpdate = getTheProduct(id);
        oldProductToBeUpdate.setName(updated.getName());
        oldProductToBeUpdate.setDescription(updated.getDescription());
        oldProductToBeUpdate.setPrice(updated.getPrice());
        oldProductToBeUpdate.setQuantity(updated.getQuantity());
        return prodRepo.save(oldProductToBeUpdate);
    }
}
