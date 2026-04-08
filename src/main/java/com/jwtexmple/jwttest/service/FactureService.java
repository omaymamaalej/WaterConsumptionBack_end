package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.ConsommationDao;
import com.jwtexmple.jwttest.dao.FactureDao;
import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.Facture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FactureService {
    @Autowired
    private ConsommationDao consommationDao;
    @Autowired
    private FactureDao factureDao;
    public Facture addFacture(Facture facture){
        return factureDao.save(facture);
    }
    public List<Facture> getfactures(){
        return (List<Facture>) factureDao.findAll();
    }
   public void deletefacture(Long numero_facture){
     factureDao.deleteById(numero_facture);
   }
    public Facture getfactureByNumeroFacture(Long numero_facture){
        return factureDao.findById(numero_facture).get();
    }
//    public double calculmontant(Consommation consommation){
//        double montanttotal = 0;
//        Consommation consommation1=new Consommation();
//        Facture facture = new Facture();
//        if (consommation1.getQuantite_consommation()>1 && consommation1.getQuantite_consommation()<=20 ){
//
//           double montant= consommation1.setIndex_suiv(consommation.getIndex_prec() * 200);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//        else if (consommation1.getQuantite_consommation()>=21 && consommation1.getQuantite_consommation()<=40)
//        {
//            double montant=  consommation1.setIndex_suiv(consommation.getIndex_prec()*665);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//        else if (consommation1.getQuantite_consommation()>=41 && consommation1.getQuantite_consommation()<=70)
//
//        {
//            double montant= consommation1.setIndex_suiv(consommation.getIndex_prec()*930);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//        else if (consommation1.getQuantite_consommation()>=71 && consommation1.getQuantite_consommation()<=100)
//        {
//
//            double montant=  consommation1.setIndex_suiv(consommation.getIndex_prec()*1310);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//
//        else if (consommation1.getQuantite_consommation()>=101 && consommation1.getQuantite_consommation()<=150)
//        {
//            double montant=  consommation1.setIndex_suiv(consommation.getIndex_prec()*1540);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//        else if (consommation1.getQuantite_consommation()>=151 ){
//            double montant=    consommation1.setIndex_suiv(consommation.getIndex_prec()*1990);
//            montanttotal =facture.getNouvelle_valeur();
//
//        }
//
//       return montanttotal;
//    }
}
