//package org.example.jpa_inside.controller;
//
//import lombok.RequiredArgsConstructor;
//import org.example.jpa.service.UserService;
//import org.example.jpa.entity.UserJpa;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/users/jpa")
//@RequiredArgsConstructor
//public class UserJpaController {
//
//    private final UserService userService;
//
//    @GetMapping("/user/{id}")
//    public UserJpa findById(@PathVariable("id") Long id) {
//        return userService.findUserById(id);
//    }
//
//    @GetMapping
//    public List<UserJpa> findAll() {
//        return userService.findAllUsers();
//    }
//
//    @PostMapping
//    public void saveUser(@RequestBody UserJpa user) {
//        userService.createUser(user);
//    }
//
//    @PostMapping
//    public void updateUser(@RequestBody UserJpa user) {
//        userService.updateUser(user);
//    }
//
//    @DeleteMapping("/user/{id}")
//    public void deleteUser(@PathVariable("id") Long id) {
//        userService.deleteUser(id);
//    }
//}
//
