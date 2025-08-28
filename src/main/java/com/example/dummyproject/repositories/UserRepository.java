package com.example.dummyproject.repositories;

import com.example.dummyproject.models.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, String> {

    // or a custom query could be used
    public Optional<User> findByEmail(String username);
}
