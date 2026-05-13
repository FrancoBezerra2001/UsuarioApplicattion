package com.ebac.curso.apiusuario.repository;

import com.ebac.curso.apiusuario.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}