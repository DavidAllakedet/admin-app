package sn.isi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.isi.dto.ProduitDto;
import sn.isi.service.ProduitService;

import java.util.List;

@RestController
@RequestMapping("/produit")
@AllArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    // ✅ Liste des produits
    @GetMapping
    public List<ProduitDto> getProduit() {
        return produitService.getProduit();
    }

    // ✅ Produit par ID
    @GetMapping("/{id}")
    public ProduitDto getProduit(@PathVariable int id) {
        return produitService.getProduit(id);
    }

    // ✅ Création
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProduitDto createProduit(@Valid @RequestBody ProduitDto produitDto) {
        return produitService.createProduit(produitDto);
    }

    // ✅ Mise à jour
    @PutMapping("/{id}")
    public ProduitDto updateProduit(@PathVariable int id,
                                    @Valid @RequestBody ProduitDto produitDto) {
        return produitService.updateProduit(id, produitDto);
    }

    // ✅ Suppression
    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable int id) {
        produitService.deleteProduit(id);
    }
}
