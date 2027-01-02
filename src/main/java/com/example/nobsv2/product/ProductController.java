package com.example.nobsv2.product;

import com.example.nobsv2.exceptions.ProductNotFoundException;
import com.example.nobsv2.product.model.ErrorResponse;
import com.example.nobsv2.product.model.Product;
import com.example.nobsv2.product.model.ProductDTO;
import com.example.nobsv2.product.model.UpdateProductCommand;
import com.example.nobsv2.product.services.*;
import org.springframework.http.HttpStatus;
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
    private final SearchProductService searchProductService;

    public ProductController(CreateProductService createProductService,
                             UpdateProductService updateProductService,
                             GetAllProductsService getAllProductsService,
                             GetProductByIdService getProductByIdService,
                             DeleteProductService deleteProductService,
                             SearchProductService searchProductService) {
        this.createProductService = createProductService;
        this.updateProductService = updateProductService;
        this.getAllProductsService = getAllProductsService;
        this.getProductByIdService = getProductByIdService;
        this.deleteProductService = deleteProductService;
        this.searchProductService = searchProductService;
    }


    @PostMapping("/product")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody Product product){
        return createProductService.execute(product);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        return getAllProductsService.execute(null);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Integer id){

        return getProductByIdService.execute(id);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Integer id, @RequestBody Product product){

        return updateProductService.execute(new UpdateProductCommand(id, product));
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id){

        return deleteProductService.execute(id);
    }

    @GetMapping("/product/search")
    public ResponseEntity<List<ProductDTO>> searchProductByName(@RequestParam String name){
        return searchProductService.execute(name);
    }


}
