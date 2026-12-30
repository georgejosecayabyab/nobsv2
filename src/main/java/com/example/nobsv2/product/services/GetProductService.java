package com.example.nobsv2.product.services;

import com.example.nobsv2.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class GetProductService implements Query<Void, String> {

    public GetProductService() {
    }

    @Override
    public ResponseEntity<String> execute(Void input) {
        return null;
    }
}
