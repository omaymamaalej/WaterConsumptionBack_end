package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.service.CapteurService;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:8080")
@RestController
public class CapteurController {
    @Autowired
    private CapteurService capteurService;
    @PostMapping("/addCapteur")
    public String addCapteur(@RequestBody Capteur capteur){
       capteurService.addCapteur(capteur);
        return "capteur Added Successfully...";
    }
    @GetMapping("/capteurs")
    public List<Capteur> getCapteurs(){
        System.out.println("Capteurs..");
        return capteurService.getCapteur();
    }
    @GetMapping("/capteur/{id}")
    public Capteur getCapteurById(@PathVariable("id") Long id){

        return capteurService.getCapteurByid(id);
    }
    @PutMapping("/updateCapteur/{id}")
    public String updateCapteur(@PathVariable("id") Long id, @RequestBody Capteur capteur){
        capteurService.updateCapteur(id, capteur);
        return "Capteur Updated Successfully...";
    }
    //@DeleteMapping("/deleteCapteur/{id}")
    //public ResponseEntity<String> deleteCapteur(@PathVariable("id") Long id){
     //   capteurService.deleteCapteur(id);
      //  return ResponseEntity.ok("Capteur deleted successfully");
    //}

    @DeleteMapping("deleteCapteur/{id}")
    public ResponseEntity<String> deleteCapteur(@PathVariable Long id) {
        capteurService.deleteCapteur(id);
        return ResponseEntity.ok("Capteur deleted successfully");
    }
}
