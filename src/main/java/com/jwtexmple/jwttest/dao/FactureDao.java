package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.Facture;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FactureDao extends CrudRepository<Facture, Long> {
    @Query(" SELECT c FROM Facture c WHERE c.user.id =:id")
    Facture findFactureByUser(@Param("id")Long id);
}
