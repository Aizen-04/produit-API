package com.crud.produit.controller;

import com.crud.produit.model.Produit;
import com.crud.produit.service.ProduitService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @Operation(summary = "Test Endpoint")
    @GetMapping("/hello")
    public String sayHello() {
        return "Say Hello!!";
    }

    @Operation(summary = "liste de tous les produits")
    @GetMapping("/listProduit")
    public List<Produit> allProduit() {
        return produitService.getAllproduit();
    }

    @Operation(summary = "créer un produit")
    @PostMapping("/createProduit")
    public Produit create(@RequestBody Produit produit) {
        return produitService.createProduit(produit);
    }
}
