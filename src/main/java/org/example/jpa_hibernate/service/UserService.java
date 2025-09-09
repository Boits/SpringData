package org.example.jpa_hibernate.service;

import lombok.RequiredArgsConstructor;
import org.example.jpa_hibernate.entity.User;
import org.example.jpa_hibernate.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> findUsers() {
//       List<User> users = userRepository.findAll();
        //решение проблемы n+1
        List<User> users = userRepository.findAllUsers();

        users.forEach(u -> System.out.println(u.getOrders())); //N+1 проблема возникает тут.

        return users;
    }

    public List<User> getByLastName(String lastName) {
        return userRepository.findByLastName(lastName);
    }

    public List<User> getByFirstName(String firstName) {
        return userRepository.findByFirstName(firstName);
    }

    public Optional<User> getById(Long id) {
        return userRepository.findById(id);
    }

    //@Transactional - хорошая практика, но тут не нужна потому что у встроенных уже есть эта аннотация
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    //@Transactional - хорошая практика, но тут не нужна потому что у встроенных уже есть эта аннотация
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
