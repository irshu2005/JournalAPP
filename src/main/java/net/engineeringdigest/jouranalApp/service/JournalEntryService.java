package net.engineeringdigest.jouranalApp.service;

import net.engineeringdigest.jouranalApp.entity.JournalEntry;
import net.engineeringdigest.jouranalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Component
public class JournalEntryService {
    @Autowired
    public JournalEntryRepository journalEntryRepository;

    public JournalEntry saveEntry(JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }


    public Optional<JournalEntry> findById(ObjectId id) {
        return journalEntryRepository.findById(id.toHexString());
        // OR just return journalEntryRepository.findById(id) if your repo uses ObjectId
    }


}
