package com.mro.labprobes.repository;
import com.mro.labprobes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository; //It allows to make operations SQL without to write any code line. ORM

//This interface allows to inherit all the CRUD methods required to work:
public interface UserRepository 
extends JpaRepository<User, Long> { // User is the entity used to work. Long is the type of id of the entity. <> is used to specify parameters of generic type.
}




