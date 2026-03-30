package com.example.hibernatedemo.repository;

import com.example.hibernatedemo.entity.Clazz;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClazzRepository extends JpaRepository<Clazz, Long> {

    @EntityGraph(attributePaths = "students")
    Optional<Clazz> findWithStudentsById(Long id);
}
