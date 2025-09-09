//package org.example.jpa_inside.service;
//
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import jakarta.transaction.Transactional;
//import org.example.jpa.entity.UserJpa;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class UserService {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    @Transactional
//    public void createUser(UserJpa user) {
//        entityManager.persist(user);  // Сохранение пользователя в БД
//    }
//
//    @Transactional
//    public UserJpa findUserById(Long id) {
//        return entityManager.find(UserJpa.class, id);  // Поиск пользователя по ID
//    }
//
//    @Transactional
//    public List<UserJpa> findAllUsers() {
//        return entityManager.createQuery("SELECT u FROM UserJpa u", UserJpa.class)
//                .getResultList();  // Получение всех пользователей
//    }
//
//    @Transactional
//    public void updateUser(UserJpa user) {
//        entityManager.merge(user);  // Обновление пользователя
//    }
//
//    @Transactional
//    public void deleteUser(Long id) {
//        UserJpa user = entityManager.find(UserJpa.class, id);
//        if (user != null) {
//            entityManager.remove(user);  // Удаление пользователя
//        }
//    }
//}
//
