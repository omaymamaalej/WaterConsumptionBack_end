package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.Facture;
import com.jwtexmple.jwttest.entity.Organisme;
import com.jwtexmple.jwttest.entity.User;
import com.jwtexmple.jwttest.service.FactureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@CrossOrigin(origins = "http://localhost:8080")
@RestController
public class FactureController {

    @Autowired
    private FactureService factureService;

    @GetMapping("/factures")
    public List<Facture> getAllFactures() {
        return this.factureService.getfactures();
    }

    @PostMapping("/addFacture")
    public Facture addFacture(@RequestBody Facture facture) {
        return this.factureService.addFacture(facture);
    }

    @GetMapping("/facture/{numero_facture}")
    public Facture getFactureByNumeroFacture(@PathVariable("numero_facture") Long numero_facture) {

        return this.factureService.getfactureByNumeroFacture((numero_facture));
    }
    @DeleteMapping("/deletefacture/{numero_facture}")
    public void deleteFacture(@PathVariable("numero_facture") Long numero_facture){
         this.factureService.deletefacture(numero_facture);
    }
}





//    @GetMapping("/calculer")
//    public ModelAndView calculerFacture(@RequestParam("idClient") Long idClient, @RequestBody Consommation consommation) {
//       //  Récupérer les informations du client à partir de la base de données ou d'un autre service
//        User client = getUserById(idClient);
//
//        // Calculer le montant de la facture à partir des informations de consommation d'eau du client
//        double montantTotal = factureService.calculmontant(consommation);
//
//        // Générer une instance de Facture à partir des informations du client et du montant total
////        Facture facture = new Facture
////                (client.getNom(), client.getAdresse(), LocalDate.now(), montantTotal);
//                Facture facture = new Facture
//               (client.getUserName(), montantTotal);
//
//        // Passer la facture à la vue pour l'affichage
//        ModelAndView modelAndView = new ModelAndView("facture");
//        modelAndView.addObject("facture", facture);
//        return modelAndView;
//    }
//    private User getUserById(Long id) {
//        // Récupérer le client à partir de la base de données ou d'un autre service
//        // Retourner le client trouvé
//    }


