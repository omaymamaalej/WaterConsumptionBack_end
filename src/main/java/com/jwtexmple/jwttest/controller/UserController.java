package com.jwtexmple.jwttest.controller;
import com.jwtexmple.jwttest.configuration.Utility;
import com.jwtexmple.jwttest.dao.RoleDao;
import com.jwtexmple.jwttest.dao.UserDao;
import com.jwtexmple.jwttest.dto.PasswordDto;
import com.jwtexmple.jwttest.entity.User;
import com.jwtexmple.jwttest.service.UserService;
import com.jwtexmple.jwttest.util.JwtUtil;
import com.jwtexmple.jwttest.util.SuiviUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:8080")
@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserDao userDao;
    @Autowired
    private RoleDao roleDao;
    @Autowired
    private  JwtUtil jwtUtil;



  @PostConstruct
    public void initRolesAndUsers() {
        userService.initRolesAndUser();
    }
    @PostMapping({"/add"})
    public User adduser(@RequestBody User user)  {
             return  userService.adduser(user);

        }
//    @GetMapping("/activate/{activationKey}")
//    public void activateAccount(@PathVariable String activationkey) {
//        User user = userDao.findByActivationkey(activationkey);
//        if (user != null) {
//            user.setEnabled(true);
//            user.setActivationkey(null);
//            userDao.save(user);
//        }
//    }
        @GetMapping({"/forAdmin"})
        @PreAuthorize("hasRole('Admin')")
      public String forAdmin(){

        return "this url is only accessible to admin";
}

    @GetMapping({"/forUser"})
    @PreAuthorize("hasRole('User')")
    public String forUser(){
        return "this url is only accessible to user";


    }

    @GetMapping("/users")
    public List<User> getUsers(){
        System.out.println("Users..");
        return userService.getUsers();
    }
    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable("id") Long id){

        return userService.getUserById(id);
    }
    @GetMapping("/user")
    public User getUser(@RequestParam Long id){

        return userService.getUserById(id);
    }
    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable("id") Long id, @RequestBody User user){
        userService.updateUser(id, user);
        return "User Updated Successfully...";
    }
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id){
        userService.deleteUser(id);
        return "User Deleted Successfully...";
    }
    @GetMapping(path = "/checkToken")
    public ResponseEntity<String> checkToken() {

        try {
            return userService.checkToken();
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return SuiviUtils.getResponseEntity("true",HttpStatus.INTERNAL_SERVER_ERROR);
    }
//    @PutMapping("/updateuserbytoken")
//    public String updateUserbytoken(@RequestHeader(value="Authorization") String token) {
//
//          String username = jwtUtil.getUserNameFromToken(token);
//          return "username : "+username;
////        User currentuser = userDao.findByUserName(username).get();
////
////          if((currentuser == null) && jwtUtil.isTokenExpired(token)){
////            return null;
////         }
////       currentuser.setEmail(user.getEmail());
////          currentuser.setUserFirstName(user.getUserFirstName());
////          currentuser.setUserLastName(user.getUserLastName());
////          currentuser.setUserName(user.getUserName());
////        return userDao.save(currentuser);
//
//    }








    /*
    @PostMapping(path = "/changePassword")
    ResponseEntity<String> changePassword(@RequestBody Map<String, String> requestMap){
        try {
            return  userService.changePassword(requestMap);
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return SuiviUtils.getResponseEntity("",HttpStatus.INTERNAL_SERVER_ERROR);
    }*/
   /* @PutMapping("/{userId}/password")
    public ResponseEntity<Void> changePassword(@PathVariable Long userId, @RequestBody PasswordDto request) {
        userService.changePassword(userId, request.getOldPassword(), request.getNewPassword());
        return ResponseEntity.ok().build();
    }*/


   /* @PostMapping("/forgotpassword")
    ResponseEntity<String> forgotPassword(@RequestBody Map<String, String> requestMap){
        try {
            return userService.(requestMap);
        }catch (Exception ex){
            ex.printStackTrace();
        }return SuiviUtils.getResponseEntity("",HttpStatus.INTERNAL_SERVER_ERROR);
    }
*/
}
