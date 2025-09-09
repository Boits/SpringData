package org.example.jpa_hibernate.repository;

import org.example.jpa_hibernate.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByLastName(String lastName);

    @Query("SELECT u FROM User u WHERE u.firstName = :firstName")
    List<User> findByFirstName(@Param("firstName") String firstName);

    //1ое решение n+1
//    @EntityGraph(attributePaths = {"address", "orders"}, type = EntityGraph.EntityGraphType.LOAD)
//    List<User> findAll();

    //2ое решение n+1
    @Query("SELECT u FROM User u " +
            "LEFT JOIN FETCH u.address a " +
            "LEFT JOIN FETCH u.orders o")
    List<User> findAllUsers();

}
