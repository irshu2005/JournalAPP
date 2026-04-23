package net.engineeringdigest.jouranalApp.repository;

import net.engineeringdigest.jouranalApp.entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, String>{
}
