package com.edu.seu.labfinal.repo;

import com.edu.seu.labfinal.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User ,String> {
    Optional<User> findByNameAndPassword(String name, String password);
}
