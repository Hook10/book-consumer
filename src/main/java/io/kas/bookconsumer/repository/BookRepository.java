package io.kas.bookconsumer.repository;


import io.kas.bookconsumer.model.Book;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookRepository extends ReactiveMongoRepository<Book, UUID> {
}
