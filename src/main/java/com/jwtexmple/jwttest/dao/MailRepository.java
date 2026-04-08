package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.EmailMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.mail.MailMessage;
import org.springframework.stereotype.Repository;

@Repository
public interface MailRepository extends CrudRepository<EmailMessage,Long> {
}
