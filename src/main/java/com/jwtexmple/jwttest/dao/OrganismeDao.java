package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.Organisme;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganismeDao extends CrudRepository<Organisme,Long> {
    @Query(" SELECT c FROM Organisme c WHERE c.user.id =:id")
    Organisme findOrganismeByOrganisme(@Param("id")Long id);
}
