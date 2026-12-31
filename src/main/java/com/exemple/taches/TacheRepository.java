package com.exemple.taches;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TacheRepository extends JpaRepository<Tache, Long> {

    List<Tache> findAllByOrderByIdAsc();
}
