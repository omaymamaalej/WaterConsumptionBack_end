package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Consommation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsommationDao extends CrudRepository<Consommation,Long> {
    @Query(" SELECT c FROM Consommation c WHERE c.capteur.id =:id")
    Consommation findConsommationByCapteur(@Param("id")Long id);
}
