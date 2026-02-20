package org.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface LosJojosRepository extends MongoRepository<LosJojos, String> {
}
