package org.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.example.model.Pais;

@Repository
public interface PaisRepository extends MongoRepository<Pais, String> {
}
