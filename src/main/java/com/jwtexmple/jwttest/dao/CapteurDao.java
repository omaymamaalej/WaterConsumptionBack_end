package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.Organisme;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CapteurDao extends CrudRepository<Capteur,Long> {
    @Query(" SELECT c FROM Capteur c WHERE c.organisme.id =:id")
    Capteur findOrganismeByCapteur(@Param("id")Long id);
}
