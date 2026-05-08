package org.example.labo2.repository;

import org.example.labo2.entity.Pirata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
@EnableJpaRepositories

public interface PirataRepository extends JpaRepository<Pirata, UUID> {

}