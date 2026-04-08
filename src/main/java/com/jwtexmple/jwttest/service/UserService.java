package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.*;
import com.jwtexmple.jwttest.entity.*;
import com.jwtexmple.jwttest.util.SuiviUtils;
import org.assertj.core.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.*;


@Service
public class UserService {
    @Autowired
    private UserDao userDao;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleDao roleDao;
    @Autowired
    private CapteurDao capteurDao;
    @Autowired
    private EmailService emailService;
    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private OrganismeDao organismeDao;
    @Autowired FactureDao factureDao;
    @PersistenceContext
    private EntityManager entityManager;

    public User adduser(User user) {
        Role role = roleDao.findById("User").get();
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);
        user.setPass(user.getUserPassword());
        user.setUserPassword(getEncoderPassword(user.getUserPassword()));
        user.setActivationkey(UUID.randomUUID().toString());
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Confirmation de l'inscription");
        message.setText("Bonjour"+ " "+ user.getUserName()+","+"\r\n\r\n"+"Vous avez déjà inscrit à cette application. Voici ci-joint vos informations pour pouvoir se connecter à l'application:"
                +"\r\n\r\n"+"Nom d'utilisateur:"+" "+user.getUserName()+"\r\n\r\n"+"Mot de passe:"+" "+user.getPass());



//                "Nom d'utilisateur :"+user.getUserName()+ "Mot de passe :"+(user.getUserPassword()));

//        Bonjour,\r\n\r\nCeci est un message de test.\r\n\r\nCordialement,\r\nMon nom
        mailSender.send(message);
        return userDao.save(user);
//        // send activation email



    }
//    public void sendVerificationEmail(User user)
//          throws MessagingException, UnsupportedEncodingException {
//        String toAddress = user.getEmail();
//        String fromAddress = "oussamaghouila9@gmail.com";
//        String senderName = "Suivi A Distance";
//        String subject = "Please verify your account";
//        MimeMessage message = mailSender.createMimeMessage();
//        MimeMessageHelper helper = new MimeMessageHelper(message);
//        helper.setFrom(fromAddress, senderName);
//        helper.setTo(toAddress);
//        helper.setSubject(subject);
//        mailSender.send(message);
////        content = content.replace("[[name]]", user.getUserName());
//
//
//    }
//
//MimeMessage message = mailSender.createMimeMessage();
//MimeMessageHelper helper = new MimeMessageHelper(message);
//helper.setFrom(fromAddress, senderName);
//helper.setTo(toAddress);
//helper.setSubject(subject);
//content = content.replace("[[name]]", user.getUserName());
//String verifyURL = siteURL + "/verify?code=" + user.getVerificationCode();
//content = content.replace("[[URL]]", verifyURL);
//helper.setText(content, true);
//
//mailSender.send(message);
//
//    }


    public List<User> getUsers() {
        return (List<User>) userDao.findAll();
    }


    public User getUserById(Long id) {
        return userDao.findById(id).get();
    }



    public User updateUser(Long id, User user) {
        User user1 = userDao.findById(id).get();
        user1.setUserName(user.getUserName());
        user1.setUserFirstName(user.getUserFirstName());
        user1.setUserLastName(user.getUserLastName());
        user1.setUserNumero(user.getUserNumero());
        user1.setEmail(user.getEmail());
        user1.setUserPassword(getEncoderPassword(user.getUserPassword()));
        return userDao.save(user1);
    }

    public  void deleteUser(Long id) {
        Organisme organisme=organismeDao.findOrganismeByOrganisme(id);
        Facture facture =factureDao.findFactureByUser(id);
        if (organisme == null && facture == null){

        userDao.deleteById(id);
       }
        organismeDao.deleteById(organisme.getId());
        factureDao.deleteById(facture.getNumero_facture());
        userDao.deleteById(id);
    }



  public void initRolesAndUser() {
      Role adminRole = new Role();
      adminRole.setRolename("Admin");
      adminRole.setRoleDescription("Admin role");
      roleDao.save(adminRole);

      Role userRole = new Role();
      userRole.setRolename("User");
      userRole.setRoleDescription("Default role for newly created record");
      roleDao.save(userRole);
      Role role = roleDao.findById("Admin").get();
      List<User> users = getUsers();
      User adminUser = new User();
      adminUser.setUserName("adminadmin2022");
      adminUser.setUserPassword(getEncoderPassword("adminadmin2022"));
      adminUser.setUserFirstName("admin");
      adminUser.setUserLastName("admin");
      adminUser.setEmail("admin@gmail.com");
      Set<Role> adminRoles = new HashSet<>();
      adminRoles.add(adminRole);
      adminUser.setRoles(adminRoles);

      if (users.size() == 0){
          userDao.save(adminUser);

      } else {
            
          users.stream().forEach((user) -> {
              user.getRoles().forEach((roleUser) ->{
                  if(roleUser.getRolename() == role.getRolename()){
                      userDao.save(adminUser);
                  }
              });
          });


      }






    }

public String getEncoderPassword(String password){
        return passwordEncoder.encode(password);
}

    public ResponseEntity<String> checkToken() {
        return SuiviUtils.getResponseEntity("true",HttpStatus.OK);
    }
   /* public ResponseEntity<String> changePassword(Map<String, String> requestMap) {
        try {
            User userObj=userDao.findById(getUserById(getUserById(int id )));
            if (!userObj.equals(null)){
                if(userObj.getUserPassword().equals(requestMap.get("oldPassword"))){
                    userObj.setUserPassword(requestMap.get("newPassword"));
                    userDao.save(userObj);
                    return SuiviUtils.getResponseEntity("password updated successfully",HttpStatus.OK);
                }
                return SuiviUtils.getResponseEntity("incorrect old password",HttpStatus.BAD_REQUEST);
            }
            return SuiviUtils.getResponseEntity("incorrect old password",HttpStatus.BAD_REQUEST);
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return SuiviUtils.getResponseEntity("",HttpStatus.BAD_REQUEST);
    }*/
   public void changePassword(Long userId, String oldPassword, String newPassword) {
       User user = userDao.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

       if (!passwordEncoder().matches(oldPassword, user.getUserPassword())) {
           throw new RuntimeException("Invalid old password");
       }

       user.setUserPassword(passwordEncoder().encode(newPassword));
       userDao.save(user);
   }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

   /* public ResponseEntity<String> forgotPassword(Map<String, String> requestMap) {
        try {
            User user=userDao.findByEmail(requestMap.get("email"));
            if (!Objects.isNull(user) && !Strings.isNullOrEmpty(user.getEmail())){
                emailService.forgetMail(user.getEmail(),"credential from manage system", user.getUserPassword());
                return SuiviUtils.getResponseEntity("check your mail",HttpStatus.OK);

            }
        }catch (Exception ex){
            ex.printStackTrace();;
        }
        return SuiviUtils.getResponseEntity("credential from manage system",HttpStatus.INTERNAL_SERVER_ERROR);
    }*/
    public User getUserByEmail(String email) {
        return userDao.findByEmail(email);
    }

    public void updateUser(User user) {
        userDao.save(user);
    }
}