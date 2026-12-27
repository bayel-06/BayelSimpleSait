package com.example.BayelSimpleSait.repository;

import com.example.BayelSimpleSait.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel,Long> {
    List<UserModel> findByUsernameContainingIgnoreCase(String username);


    List<UserModel> findByUsername(String username);



    long deleteByUsername(String username);




}
