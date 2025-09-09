package org.example.jpa_hibernate.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpa_hibernate.entity.User;
import org.example.jpa_hibernate.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<User> findUsers() {
        return userService.findUsers();
    }

    @GetMapping("/user/lastName/{lastName}")
    public List<User> findByLastName(@PathVariable("lastName") String lastName) {
        return userService.getByLastName(lastName);
    }

    @GetMapping("/user/firstName/{firstName}")
    public List<User> getByFirstName(@PathVariable("firstName") String firstName) {
        return userService.getByFirstName(firstName);
    }

    @GetMapping("/user/{id}")
    public Optional<User> findById(@PathVariable("id") Long id) {
        return userService.getById(id);
    }

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @DeleteMapping("/user/{id}")
    public void deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
    }
}
