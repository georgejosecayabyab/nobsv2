package com.example.nobsv2.product;

import com.example.nobsv2.product.model.Product;
import com.example.nobsv2.product.model.ProductDTO;
import com.example.nobsv2.product.services.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final CreateProductService createProductService;
    private final UpdateProductService updateProductService;
    private final GetAllProductsService getAllProductsService;
    private final GetProductByIdService getProductByIdService;
    private final DeleteProductService deleteProductService;

    public ProductController(CreateProductService createProductService,
                             UpdateProductService updateProductService,
                             GetAllProductsService getAllProductsService,
                             GetProductByIdService getProductByIdService,
                             DeleteProductService deleteProductService) {
        this.createProductService = createProductService;
        this.updateProductService = updateProductService;
        this.getAllProductsService = getAllProductsService;
        this.getProductByIdService = getProductByIdService;
        this.deleteProductService = deleteProductService;
    }


    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody Product product){
        return createProductService.execute(product);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        return getAllProductsService.execute(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Integer id){

        return getProductByIdService.execute(id);
    }

    @PutMapping
    public ResponseEntity<String> updateProduct(){
        return updateProductService.execute(null);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteProduct(){
        return deleteProductService.execute(null);
    }
}
