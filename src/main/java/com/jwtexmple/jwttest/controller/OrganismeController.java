package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.dao.OrganismeDao;
import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.entity.Organisme;
import com.jwtexmple.jwttest.service.OrganismeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:8080")
@RestController
public class OrganismeController {
    @Autowired
    private OrganismeService organismeService;
    @PostMapping("/addOrganisme")
    public String addOrganisme(@RequestBody Organisme organisme){
        organismeService.addorganisme(organisme);
        return " organisme Added Successfully...";
    }
    @GetMapping("/organismes")
    public List<Organisme> getOrganismes(){
        System.out.println("Organismes.");
        return organismeService.getOrganisme();
    }
    @GetMapping("/organisme/{id}")
    public Organisme getOrganismeById(@PathVariable("id") Long id){

        return organismeService.getOrganismeByid(id);
    }
    @PutMapping("/updateOrganisme/{id}")
    public String updateOrganisme(@PathVariable("id") Long id, @RequestBody Organisme organisme){
       organismeService.updateOrganisme(id, organisme);
        return "organisme Updated Successfully...";
    }
    @DeleteMapping("/deleteOrganisme/{id}")
    public String deleteCapteur(@PathVariable("id") Long id){
        organismeService.deleteOrganisme(id);
        return "organisme Deleted Successfully...";
    }
}
