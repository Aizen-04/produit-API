package com.crud.produit.service;

import com.crud.produit.model.Produit;
import com.crud.produit.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<Produit> getAllproduit() {
        return produitRepository.findAll();
    }

    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit getProduitById(Long id) {
        Optional<Produit> optionalProduit = produitRepository.findById(id);

        if(optionalProduit.isEmpty()) {
            throw new RuntimeException("Produit Inexistant");
        }
        return optionalProduit.get();
    }

    public String deleteProduitById(Long id) {
        Optional<Produit> optionalProduit = produitRepository.findById(id);

        if(optionalProduit.isEmpty()) {
            throw new RuntimeException("Suppression Impossible, Produit Inexistant");
        }
        produitRepository.delete(optionalProduit.get());
        return "Produit Supprimé Avec Succes";
    }

    public Produit modifierProduitById(Long id, Produit produit) {
        Optional<Produit> optionalProduit = produitRepository.findById(id);

        if(optionalProduit.isEmpty()) {
            throw new RuntimeException("Modification Impossible, Produit Inexistant");
        }
        Produit produitAmodifier = optionalProduit.get();
        produitAmodifier.setName(produit.getName());
        produitAmodifier.setPrice(produit.getPrice());

        return produitRepository.save(produitAmodifier);
    }
}
