package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.service.CapteurService;
import com.jwtexmple.jwttest.service.ConsommationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;
import java.util.List;

@CrossOrigin(origins = "http://localhost:8080")
@RestController
public class ConsommationController {
    @Autowired
    private ConsommationService consommationService;
    @PostMapping("/addConsommation")
    public String addConsommation(@RequestBody Consommation consommation){
        consommationService.addConsommation(consommation);
        return "Consommation Added Successfully...";
    }
    @GetMapping("/consommations")
    public List<Consommation> getConsommations(){
        System.out.println("Consommations..");
        return consommationService.getConsommations();
    }
    @GetMapping("/consommation/{id}")
    public Consommation getConsommationById(@PathVariable("id") Long id){

        return consommationService.getconsommationdaoByid(id);
    }
    @PutMapping("/updateConsommation/{id}")
    public String updateCapteur(@PathVariable("id") Long id, @RequestBody Consommation consommation){
        consommationService.updateConsommation(id,consommation);
        return "Consommation Updated Successfully...";
    }
    @DeleteMapping("/deleteConsommation/{id}")
    public String deleteConsommation(@PathVariable("id") Long id){
        consommationService.deleteConsommation(id);
        return "User Deleted Successfully...";
    }
    @GetMapping("/consommation/capteur/{valeur}")
    public void getConsommation(@PathVariable("valeur") Long valeur){

        System.out.println(valeur);
    }

}
